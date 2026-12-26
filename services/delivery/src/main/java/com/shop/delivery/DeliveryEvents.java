package com.shop.delivery;
import com.fasterxml.jackson.databind.*;import java.util.*;import org.springframework.kafka.annotation.KafkaListener;import org.springframework.stereotype.Component;import org.springframework.web.bind.annotation.*;import org.springframework.http.*;import org.springframework.web.server.ResponseStatusException;
@Component public class DeliveryEvents{
 private final DeliveryRepository repo;private final ObjectMapper json;public DeliveryEvents(DeliveryRepository r,ObjectMapper j){repo=r;json=j;}
 @KafkaListener(topics="payments.completed") public void startFulfillment(String payload){try{Map<String,Object> event=json.readValue(payload,new com.fasterxml.jackson.core.type.TypeReference<>(){});String order=String.valueOf(event.get("orderNumber"));if(!repo.findByOwner(order).isEmpty())return;Map<String,Object> shipment=new LinkedHashMap<>(event);shipment.put("trackingNumber","HVTRK-"+UUID.randomUUID().toString().substring(0,10).toUpperCase());shipment.put("status","PACKING");repo.save(new DeliveryRecord(order,"PACKING",json.writeValueAsString(shipment)));}catch(Exception ex){throw new IllegalStateException("Shipment could not be created",ex);}}
}
