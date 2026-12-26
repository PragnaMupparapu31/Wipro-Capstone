package com.shop.inventory;
import java.util.*;import org.springframework.data.jpa.repository.JpaRepository;
public interface InventoryRepository extends JpaRepository<InventoryRecord,Long>{List<InventoryRecord> findByOwner(String owner);}
