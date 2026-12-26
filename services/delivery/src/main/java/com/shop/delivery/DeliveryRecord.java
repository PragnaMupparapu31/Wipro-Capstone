package com.shop.delivery;
import jakarta.persistence.*;
@Entity @Table(name="delivery_records") public class DeliveryRecord{
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
 @Column(length=120) public String owner;
 @Column(length=80) public String status;
 @Lob @Column(nullable=false) public String document;
 @Column(nullable=false) public java.time.Instant createdAt=java.time.Instant.now();
 protected DeliveryRecord(){} public DeliveryRecord(String owner,String status,String document){this.owner=owner;this.status=status;this.document=document;}
}

