package com.shop.notification;
import jakarta.persistence.*;
@Entity @Table(name="notification_records") public class NotificationRecord{
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
 @Column(length=120) public String owner;
 @Column(length=80) public String status;
 @Lob @Column(nullable=false) public String document;
 @Column(nullable=false) public java.time.Instant createdAt=java.time.Instant.now();
 protected NotificationRecord(){} public NotificationRecord(String owner,String status,String document){this.owner=owner;this.status=status;this.document=document;}
}

