package com.example.productmanagement.service;

import com.example.productmanagement.entity.Product;
import com.example.productmanagement.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    // Constructor injection
    @Autowired
    public ProductServiceImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public List<Product> getAllProducts() {
        // Lấy tất cả sản phẩm
        return productRepository.findAll();
    }

    @Override
    public Optional<Product> getProductById(Long id) {
        // Tìm theo ID, trả về Optional
        return productRepository.findById(id);
    }

    @Override
    public Product saveProduct(Product product) {
        // Tạo mới hoặc update (save sẽ tự xử lý)
        return productRepository.save(product);
    }

    @Override
    public void deleteProduct(Long id) {
        // Xoá theo ID
        productRepository.deleteById(id);
    }

    @Override
    public List<Product> searchProducts(String keyword) {
        // Tìm theo name chứa keyword
        return productRepository.findByNameContaining(keyword);
    }

    @Override
    public List<Product> getProductsByCategory(String category) {
        // Tìm theo category
        return productRepository.findByCategory(category);
    }
}
