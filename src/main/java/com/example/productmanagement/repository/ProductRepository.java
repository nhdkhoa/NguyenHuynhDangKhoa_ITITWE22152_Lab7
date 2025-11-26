package com.example.productmanagement.repository;

import com.example.productmanagement.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    // Find all products in a given category
    List<Product> findByCategory(String category);

    // Search products where name contains keyword (case-sensitive depends on collation)
    List<Product> findByNameContaining(String keyword);

    // Check if a product with this code already exists
    boolean existsByProductCode(String productCode);

    // (optional extra – useful later in lab)
    List<Product> findByPriceBetween(BigDecimal minPrice, BigDecimal maxPrice);
}
