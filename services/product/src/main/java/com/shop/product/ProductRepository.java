package com.shop.product;
import java.util.*;import org.springframework.data.jpa.repository.JpaRepository;
public interface ProductRepository extends JpaRepository<Product,Long>{List<Product> findByActiveTrue();List<Product> findByActiveTrueAndCategoryIgnoreCase(String category);List<Product> findByActiveTrueAndNameContainingIgnoreCase(String name);boolean existsByNameIgnoreCase(String name);java.util.Optional<Product> findByNameIgnoreCase(String name);}
