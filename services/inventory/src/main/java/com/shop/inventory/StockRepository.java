package com.shop.inventory;
import java.util.*;import jakarta.persistence.LockModeType;import org.springframework.data.jpa.repository.*;import org.springframework.data.repository.query.Param;
public interface StockRepository extends JpaRepository<StockItem,Long>{boolean existsByProductId(Long productId);@Lock(LockModeType.PESSIMISTIC_WRITE)@Query("select s from StockItem s where s.productId=:productId")Optional<StockItem> lockByProductId(@Param("productId")Long productId);}
