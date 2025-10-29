package com.ecommerce.ecommerce_backend;

import com.ecommerce.ecommerce_backend.entity.Product;
import com.ecommerce.ecommerce_backend.entity.User;
import com.ecommerce.ecommerce_backend.repository.ProductRepository;
import com.ecommerce.ecommerce_backend.repository.UserRepository;
import com.ecommerce.ecommerce_backend.service.ProductService;
import com.ecommerce.ecommerce_backend.service.UserService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;

@SpringBootTest
public class ServiceTest {

    @Autowired
    private ProductService productService;

    @Autowired
    private UserService userService;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private UserRepository userRepository;

    @Test
    void testProductService() {
        // Clean up any existing test data first
        productRepository.deleteAll();

        Product product = new Product();
        product.setName("Test Laptop");
        product.setDescription("High-performance laptop for testing");
        product.setPrice(new BigDecimal("999.99"));
        product.setStockQuantity(50);
        product.setCategory("Electronics");
        product.setImageUrl("laptop.jpg");

        Product savedProduct = productService.createProduct(product);
        System.out.println("Service Test - Saved Product: " + savedProduct.getName());

        var products = productService.getAllProducts();
        System.out.println("Total Products: " + products.size());
    }

    @Test
    void testUserService() {
        // Clean up any existing test data first
        userRepository.deleteAll();

        User user = new User();
        user.setEmail("testuser@example.com");
        user.setPassword("securepassword");
        user.setFirstName("Jane");
        user.setLastName("Smith");
        user.setPhoneNumber("9876543210");
        user.setAddress("456 Oak Avenue");

        User savedUser = userService.createUser(user);
        System.out.println("Service Test - Saved User: " + savedUser.getEmail());

        var users = userService.getAllUsers();
        System.out.println("Total Users: " + users.size());
    }
}
