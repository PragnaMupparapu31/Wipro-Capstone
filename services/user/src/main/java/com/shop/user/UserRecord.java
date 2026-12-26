package com.shop.user;
import jakarta.persistence.*;
@Entity @Table(name="user_records") public class UserRecord{
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
 @Column(length=120) public String owner;
 @Column(length=80) public String status;
 @Lob @Column(nullable=false) public String document;
 @Column(nullable=false) public java.time.Instant createdAt=java.time.Instant.now();
 protected UserRecord(){} public UserRecord(String owner,String status,String document){this.owner=owner;this.status=status;this.document=document;}
}

