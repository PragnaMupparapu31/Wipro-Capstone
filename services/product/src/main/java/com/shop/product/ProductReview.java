package com.shop.product;
import jakarta.persistence.*;import java.time.Instant;
@Entity @Table(name="product_reviews") public class ProductReview{
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY)public Long id;
 @Column(nullable=false)public Long productId;
 @Column(nullable=false)public String customerEmail;
 @Column(nullable=false)public int rating;
 @Column(length=500,nullable=false)public String comment;
 @Column(nullable=false)public Instant createdAt=Instant.now();
 protected ProductReview(){}public ProductReview(Long productId,String email,int rating,String comment){this.productId=productId;customerEmail=email;this.rating=rating;this.comment=comment;}
}
