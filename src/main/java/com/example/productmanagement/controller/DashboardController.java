package com.example.productmanagement.controller;

import com.example.productmanagement.entity.Product;
import com.example.productmanagement.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/dashboard")
public class DashboardController {

    private final ProductService productService;

    @Autowired
    public DashboardController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public String showDashboard(Model model) {
        long totalProducts = productService.countAllProducts();

        List<String> categories = productService.getAllCategories();
        Map<String, Long> productsByCategory = new LinkedHashMap<>();
        for (String category : categories) {
            long count = productService.countByCategory(category);
            productsByCategory.put(category, count);
        }

        BigDecimal totalValue = productService.calculateTotalInventoryValue();
        BigDecimal averagePrice = productService.calculateAverageProductPrice();
        List<Product> lowStockProducts = productService.findLowStockProducts(10);
        List<Product> recentProducts = productService.findRecentProducts();

        model.addAttribute("totalProducts", totalProducts);
        model.addAttribute("productsByCategory", productsByCategory);
        model.addAttribute("totalValue", totalValue);
        model.addAttribute("averagePrice", averagePrice);
        model.addAttribute("lowStockProducts", lowStockProducts);
        model.addAttribute("recentProducts", recentProducts);

        return "dashboard";
    }
}
