package com.shop.auth;
import jakarta.persistence.*;
@Entity @Table(name="accounts") public class Account {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
 @Column(nullable=false,unique=true) public String email;
 @Column(nullable=false) public String passwordHash;
 @Column(nullable=false) public String role="CUSTOMER";
 public String displayName;
 protected Account(){}
 public Account(String email,String passwordHash,String role,String displayName){this.email=email;this.passwordHash=passwordHash;this.role=role;this.displayName=displayName;}
}
