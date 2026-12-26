package com.shop.inventory;
import jakarta.persistence.*;
@Entity @Table(name="inventory_records") public class InventoryRecord{
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
 @Column(length=120) public String owner;
 @Column(length=80) public String status;
 @Lob @Column(nullable=false) public String document;
 @Column(nullable=false) public java.time.Instant createdAt=java.time.Instant.now();
 protected InventoryRecord(){} public InventoryRecord(String owner,String status,String document){this.owner=owner;this.status=status;this.document=document;}
}

