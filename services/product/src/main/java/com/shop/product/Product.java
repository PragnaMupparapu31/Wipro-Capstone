package com.shop.product;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
@Entity @Table(name="products") public class Product{
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
 @NotBlank @Column(nullable=false) public String name;
 @NotBlank @Column(nullable=false) public String category;
 @NotNull @DecimalMin("0.01") @Column(nullable=false,precision=10,scale=2) public BigDecimal price;
 @Column(length=1200) public String description;
 public String imageUrl;
 public boolean active=true;
 public double rating=0;
 public int reviewCount=0;
 protected Product(){}
 public Product(String n,String c,BigDecimal p,String d,String image){name=n;category=c;price=p;description=d;imageUrl=image;active=true;}
}
