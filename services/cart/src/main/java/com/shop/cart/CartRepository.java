package com.shop.cart;
import java.util.*;import org.springframework.data.jpa.repository.JpaRepository;
public interface CartRepository extends JpaRepository<CartRecord,Long>{List<CartRecord> findByOwner(String owner);}
