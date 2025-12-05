package com.example.productmanagement.service;

import com.example.productmanagement.entity.Product;
import com.example.productmanagement.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    @Autowired
    public ProductServiceImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    @Override
    public List<Product> getAllProducts(Sort sort) {
        return productRepository.findAll(sort);
    }

    @Override
    public Optional<Product> getProductById(Long id) {
        return productRepository.findById(id);
    }

    @Override
    public Product saveProduct(Product product) {
        return productRepository.save(product);
    }

    @Override
    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }

    @Override
    public List<Product> searchProducts(String keyword) {
        if (keyword == null || keyword.isBlank()) {
            return productRepository.findAll();
        }
        return productRepository.findByNameContaining(keyword);
    }

    @Override
    public Page<Product> searchProducts(String keyword, Pageable pageable) {
        if (keyword == null || keyword.isBlank()) {
            return productRepository.findAll(pageable);
        }
        return productRepository.findByNameContaining(keyword, pageable);
    }

    @Override
    public List<Product> getProductsByCategory(String category) {
        if (category == null || category.isBlank()) {
            return productRepository.findAll();
        }
        return productRepository.findByCategory(category);
    }

    @Override
    public List<Product> advancedSearch(String name,
                                        String category,
                                        BigDecimal minPrice,
                                        BigDecimal maxPrice) {
        String nameParam = (name != null && !name.isBlank()) ? name.trim() : null;
        String categoryParam = (category != null && !category.isBlank()) ? category.trim() : null;
        return productRepository.searchProducts(nameParam, categoryParam, minPrice, maxPrice);
    }

    @Override
    public List<String> getAllCategories() {
        return productRepository.findAllCategories();
    }

    @Override
    public long countByCategory(String category) {
        return productRepository.countByCategory(category);
    }

    @Override
    public long countAllProducts() {
        return productRepository.count();
    }

    @Override
    public BigDecimal calculateTotalInventoryValue() {
        BigDecimal result = productRepository.calculateTotalValue();
        return result != null ? result : BigDecimal.ZERO;
    }

    @Override
    public BigDecimal calculateAverageProductPrice() {
        BigDecimal result = productRepository.calculateAveragePrice();
        return result != null ? result : BigDecimal.ZERO;
    }

    @Override
    public List<Product> findLowStockProducts(int threshold) {
        return productRepository.findLowStockProducts(threshold);
    }

    @Override
    public List<Product> findRecentProducts() {
        return productRepository.findTop5ByOrderByCreatedAtDesc();
    }
}
