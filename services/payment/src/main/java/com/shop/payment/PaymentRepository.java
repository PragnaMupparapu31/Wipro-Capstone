package com.shop.payment;
import java.util.*;import org.springframework.data.jpa.repository.JpaRepository;
public interface PaymentRepository extends JpaRepository<PaymentRecord,Long>{List<PaymentRecord> findByOwner(String owner);java.util.Optional<PaymentRecord> findByOrderReference(String orderReference);}
