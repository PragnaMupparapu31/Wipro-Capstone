package com.shop.delivery;
import java.util.*;import org.springframework.data.jpa.repository.JpaRepository;
public interface DeliveryRepository extends JpaRepository<DeliveryRecord,Long>{List<DeliveryRecord> findByOwner(String owner);}
