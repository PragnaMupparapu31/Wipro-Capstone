package com.shop.order;
import jakarta.persistence.*;import java.math.BigDecimal;import java.time.Instant;
@Entity @Table(name="orders") public class OrderRecord{
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
 @Column(nullable=false,unique=true) public String orderNumber;
 @Column(nullable=false) public String customerEmail;
 @Column(nullable=false,precision=10,scale=2) public BigDecimal total;
 @Column(nullable=false,length=40) public String status;
 @Lob @Column(nullable=false) public String itemsJson;
 public Instant createdAt=Instant.now();public String trackingNumber;
 protected OrderRecord(){}public OrderRecord(String n,String email,BigDecimal total,String status,String items){orderNumber=n;customerEmail=email;this.total=total;this.status=status;itemsJson=items;}
}
