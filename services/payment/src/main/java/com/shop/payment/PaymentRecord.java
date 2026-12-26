package com.shop.payment;
import jakarta.persistence.*;
@Entity @Table(name="payment_records") public class PaymentRecord{
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
 @Column(length=120) public String owner;
 @Column(length=80) public String status;
 @Column(length=80, unique=true) public String orderReference;
 @Column(nullable=false,columnDefinition="LONGTEXT") public String document;
 @Column(nullable=false) public java.time.Instant createdAt=java.time.Instant.now();
 protected PaymentRecord(){} public PaymentRecord(String owner,String status,String orderReference,String document){this.owner=owner;this.status=status;this.orderReference=orderReference;this.document=document;}
}

