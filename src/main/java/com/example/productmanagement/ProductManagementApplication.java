package com.example.productmanagement;

import com.example.productmanagement.entity.Product;
import com.example.productmanagement.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class ProductManagementApplication {

    public static void main(String[] args) {
        SpringApplication.run(ProductManagementApplication.class, args);
    }

    // Temporary test - you can remove this bean after verification
    @Bean
    CommandLineRunner test(ProductRepository repository) {
        return args -> {
            System.out.println("=== Testing Repository ===");

            // Count all products
            long count = repository.count();
            System.out.println("Total products: " + count);

            // Find all products
            List<Product> products = repository.findAll();
            System.out.println("\nAll products:");
            products.forEach(System.out::println);

            // Find by category
            List<Product> electronics = repository.findByCategory("Electronics");
            System.out.println("\nElectronics products: " + electronics.size());
            electronics.forEach(System.out::println);

            System.out.println("=== Test Complete ===");
        };
    }
}
