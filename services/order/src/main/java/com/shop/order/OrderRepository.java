package com.shop.order;
import java.util.*;import org.springframework.data.jpa.repository.JpaRepository;
public interface OrderRepository extends JpaRepository<OrderRecord,Long>{List<OrderRecord> findByCustomerEmailOrderByCreatedAtDesc(String customerEmail);Optional<OrderRecord> findByOrderNumber(String orderNumber);}
