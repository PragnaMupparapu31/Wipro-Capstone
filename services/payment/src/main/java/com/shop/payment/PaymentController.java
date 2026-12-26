package com.shop.payment;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {
    private static final Logger log = LoggerFactory.getLogger(PaymentController.class);
    private static final Set<String> METHODS = Set.of("UPI", "CARD", "COD");
    private final PaymentRepository repo;
    private final ObjectMapper json;
    private final KafkaTemplate<String, String> kafka;

    public PaymentController(PaymentRepository repo, ObjectMapper json, KafkaTemplate<String, String> kafka) {
        this.repo = repo;
        this.json = json;
        this.kafka = kafka;
    }

    public record CheckoutRequest(String orderNumber, BigDecimal amount, String currency, String method) {}

    @PostMapping("/checkout")
    public ResponseEntity<Map<String, Object>> checkout(
            @RequestBody CheckoutRequest request,
            @RequestHeader("X-Authenticated-User") String owner) {
        if (request.orderNumber() == null || request.orderNumber().isBlank()
                || request.amount() == null || request.amount().compareTo(BigDecimal.ZERO) <= 0
                || !"INR".equalsIgnoreCase(request.currency())
                || request.method() == null || !METHODS.contains(request.method().toUpperCase())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "A valid order, INR amount, and payment method are required");
        }

        var previous = repo.findByOrderReference(request.orderNumber());
        if (previous.isPresent()) {
            if (!owner.equalsIgnoreCase(previous.get().owner)) {
                throw new ResponseStatusException(HttpStatus.FORBIDDEN, "This order belongs to another customer");
            }
            return ResponseEntity.ok(body(previous.get()));
        }

        String method = request.method().toUpperCase();
        String status = "COD".equals(method) ? "COD_PENDING" : "PAID";
        String reference = "PAY-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        Map<String, Object> document = new LinkedHashMap<>();
        document.put("orderNumber", request.orderNumber());
        document.put("owner", owner);
        document.put("amount", request.amount());
        document.put("currency", "INR");
        document.put("method", method);
        document.put("paymentReference", reference);
        document.put("status", status);
        document.put("provider", "PURE_CART_SANDBOX");
        document.put("sandbox", true);
        document.put("message", "Sandbox payment simulation. No real payment was collected.");

        try {
            var saved = repo.save(new PaymentRecord(owner, status, request.orderNumber(), json.writeValueAsString(document)));
            Map<String, Object> event = new LinkedHashMap<>(document);
            event.put("customerEmail", owner);
            kafka.send("payments.completed", request.orderNumber(), json.writeValueAsString(event));
            return ResponseEntity.status(HttpStatus.CREATED).body(body(saved));
        } catch (Exception ex) {
            log.error("Payment record failed for order {}", request.orderNumber(), ex);
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Payment could not be recorded");
        }
    }

    @GetMapping
    public List<Map<String, Object>> list(
            @RequestHeader("X-Authenticated-User") String authenticatedUser,
            @RequestHeader(value = "X-Authenticated-Role", required = false) String role) {
        return ("ADMIN".equals(role) ? repo.findAll() : repo.findByOwner(authenticatedUser)).stream().map(this::body).toList();
    }

    @GetMapping("/{id}")
    public Map<String, Object> one(
            @PathVariable Long id,
            @RequestHeader("X-Authenticated-User") String authenticatedUser,
            @RequestHeader(value = "X-Authenticated-Role", required = false) String role) {
        var payment = repo.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Record not found"));
        if (!"ADMIN".equals(role) && !authenticatedUser.equalsIgnoreCase(payment.owner)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "This payment belongs to another customer");
        }
        return body(payment);
    }

    private Map<String, Object> body(PaymentRecord record) {
        try {
            Map<String, Object> result = json.readValue(record.document, new TypeReference<>() {});
            result.put("id", record.id);
            result.put("status", record.status);
            result.put("createdAt", record.createdAt.toString());
            return result;
        } catch (Exception ex) {
            return Map.of("id", record.id, "status", record.status);
        }
    }
}
