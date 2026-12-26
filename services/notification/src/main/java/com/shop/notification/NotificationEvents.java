package com.shop.notification;
import com.fasterxml.jackson.databind.*;import java.util.*;import org.springframework.kafka.annotation.KafkaListener;import org.springframework.stereotype.Component;
@Component public class NotificationEvents{
 private final NotificationRepository repo;private final ObjectMapper json;public NotificationEvents(NotificationRepository r,ObjectMapper j){repo=r;json=j;}
 @KafkaListener(topics="payments.completed") public void orderPaid(String payload){try{Map<String,Object> event=json.readValue(payload,new com.fasterxml.jackson.core.type.TypeReference<>(){});String customer=String.valueOf(event.get("customerEmail"));Map<String,Object> notice=new LinkedHashMap<>();notice.put("recipient",customer);notice.put("type","ORDER_CONFIRMED");notice.put("orderNumber",event.get("orderNumber"));notice.put("paymentReference",event.get("paymentReference"));notice.put("message","Your Haven order is confirmed and getting ready to ship.");repo.save(new NotificationRecord(customer,"QUEUED",json.writeValueAsString(notice)));}catch(Exception ex){throw new IllegalStateException("Notification could not be queued",ex);}}
}
