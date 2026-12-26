package com.shop.inventory;
import jakarta.validation.Valid;import jakarta.validation.constraints.Min;import jakarta.validation.constraints.NotNull;import java.util.*;import org.springframework.http.*;import org.springframework.web.bind.annotation.*;import org.springframework.web.server.ResponseStatusException;
@RestController @RequestMapping("/api/inventory/stock") public class StockController{
 private final StockRepository repo;public StockController(StockRepository r){repo=r;}
 public record StockRequest(@NotNull Long productId,@Min(0)int availableQuantity){}
 @GetMapping public List<StockItem> all(){return repo.findAll();}
 @GetMapping("/{productId}")public StockItem one(@PathVariable Long productId){return repo.lockByProductId(productId).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Stock item not found"));}
 @PutMapping("/{productId}")public StockItem update(@PathVariable Long productId,@Valid @RequestBody StockRequest input){StockItem item=repo.lockByProductId(productId).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Stock item not found"));item.availableQuantity=input.availableQuantity();return repo.save(item);}
 @PostMapping public ResponseEntity<StockItem> create(@Valid @RequestBody StockRequest input){if(repo.lockByProductId(input.productId()).isPresent())throw new ResponseStatusException(HttpStatus.CONFLICT,"Stock already exists");return ResponseEntity.status(201).body(repo.save(new StockItem(input.productId(),input.availableQuantity())));}
}
