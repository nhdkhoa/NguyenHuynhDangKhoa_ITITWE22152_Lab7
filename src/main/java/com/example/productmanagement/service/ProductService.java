package com.example.productmanagement.service;

import com.example.productmanagement.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface ProductService {

    List<Product> getAllProducts();

    List<Product> getAllProducts(Sort sort);

    Optional<Product> getProductById(Long id);

    Product saveProduct(Product product);

    void deleteProduct(Long id);

    // simple search (không phân trang)
    List<Product> searchProducts(String keyword);

    // search có phân trang (Exercise 5.3)
    Page<Product> searchProducts(String keyword, Pageable pageable);

    List<Product> getProductsByCategory(String category);

    // Exercise 5.1 – advanced search
    List<Product> advancedSearch(String name,
                                 String category,
                                 BigDecimal minPrice,
                                 BigDecimal maxPrice);

    // Exercise 5.2 – categories
    List<String> getAllCategories();

    // Exercise 8 – statistics
    long countByCategory(String category);

    long countAllProducts();

    BigDecimal calculateTotalInventoryValue();

    BigDecimal calculateAverageProductPrice();

    List<Product> findLowStockProducts(int threshold);

    List<Product> findRecentProducts();
}
