package com.example.productmanagement.controller;

import com.example.productmanagement.entity.Product;
import com.example.productmanagement.service.ProductService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Optional;

@Controller
public class ProductController {

    private final ProductService productService;

    // Constructor injection
    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    // Redirect "/" -> "/products"
    @GetMapping("/")
    public String home() {
        return "redirect:/products";
    }

    // List products + optional search by keyword
    @GetMapping("/products")
    public String listProducts(@RequestParam(value = "keyword", required = false) String keyword,
                               Model model) {
        List<Product> products;

        if (keyword != null && !keyword.trim().isEmpty()) {
            products = productService.searchProducts(keyword.trim());
            model.addAttribute("keyword", keyword);
        } else {
            products = productService.getAllProducts();
        }

        model.addAttribute("products", products);
        return "product-list"; // sẽ tạo file product-list.html sau
    }

    // Show create form
    @GetMapping("/products/new")
    public String showCreateForm(Model model) {
        Product product = new Product();
        model.addAttribute("product", product);
        model.addAttribute("pageTitle", "Add New Product");
        return "product-form"; // sẽ tạo file product-form.html sau
    }

    // Show edit form
    @GetMapping("/products/edit/{id}")
    public String showEditForm(@PathVariable("id") Long id,
                               Model model,
                               RedirectAttributes redirectAttributes) {
        Optional<Product> optionalProduct = productService.getProductById(id);

        if (optionalProduct.isEmpty()) {
            redirectAttributes.addFlashAttribute("errorMessage",
                    "Product not found with ID: " + id);
            return "redirect:/products";
        }

        model.addAttribute("product", optionalProduct.get());
        model.addAttribute("pageTitle", "Edit Product (ID: " + id + ")");
        return "product-form";
    }

    // Save product (create or update)
    @PostMapping("/products/save")
    public String saveProduct(@ModelAttribute("product") Product product,
                              RedirectAttributes redirectAttributes) {

        productService.saveProduct(product);
        redirectAttributes.addFlashAttribute("successMessage",
                "Product has been saved successfully.");

        return "redirect:/products";
    }

    // Delete product
    @GetMapping("/products/delete/{id}")
    public String deleteProduct(@PathVariable("id") Long id,
                                RedirectAttributes redirectAttributes) {

        productService.deleteProduct(id);
        redirectAttributes.addFlashAttribute("successMessage",
                "Product with ID " + id + " has been deleted.");

        return "redirect:/products";
    }
}
