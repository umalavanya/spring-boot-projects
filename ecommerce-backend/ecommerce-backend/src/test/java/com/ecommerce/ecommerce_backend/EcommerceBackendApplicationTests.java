package com.ecommerce.ecommerce_backend;

import com.ecommerce.ecommerce_backend.entity.Product;
import com.ecommerce.ecommerce_backend.entity.User;
import com.ecommerce.ecommerce_backend.repository.ProductRepository;
import com.ecommerce.ecommerce_backend.repository.UserRepository;
import com.ecommerce.ecommerce_backend.service.ProductService;
import com.ecommerce.ecommerce_backend.service.UserService;
import org.testng.annotations.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import java.math.BigDecimal;
import java.util.List ;
@SpringBootTest
class EcommerceBackendApplicationTests {

	@Autowired
	private ProductRepository productRepository;

	@Autowired
	private UserRepository userRepository;

	@Test
	void contextLoads() {
	}

	@Test
	void testCreateProduct() {
		Product product = new Product();
		product.setName("Test Product");
		product.setDescription("This is a test product");
		product.setPrice(new BigDecimal("29.99"));
		product.setStockQuantity(100);
		product.setCategory("Electronics");
		product.setImageUrl("test-image.jpg");

		Product savedProduct = productRepository.save(product);
		System.out.println("Saved Product ID: " + savedProduct.getId());
	}

	@Test
	void testCreateUser() {
		User user = new User();
		user.setEmail("test@example.com");
		user.setPassword("password123");
		user.setFirstName("John");
		user.setLastName("Doe");
		user.setPhoneNumber("1234567890");
		user.setAddress("123 Test Street");

		User savedUser = userRepository.save(user);
		System.out.println("Saved User ID: " + savedUser.getId());
	}


	// Add this to your existing test class or create a new test
	@Test
	void testProductService() {
		Product product = new Product();
		product.setName("Laptop");
		product.setDescription("High-performance laptop");
		product.setPrice(new BigDecimal("999.99"));
		product.setStockQuantity(50);
		product.setCategory("Electronics");
		product.setImageUrl("laptop.jpg");

		ProductService productService = null;
		Product savedProduct = productService.createProduct(product);
		System.out.println("Service Test - Saved Product: " + savedProduct.getName());

		List<Product> products = productService.getAllProducts();
		System.out.println("Total Products: " + products.size());
	}

	@Test
	void testUserService() {
		User user = new User();
		user.setEmail("user@example.com");
		user.setPassword("securepassword");
		user.setFirstName("Jane");
		user.setLastName("Smith");
		user.setPhoneNumber("9876543210");
		user.setAddress("456 Oak Avenue");

		UserService userService = null;
		User savedUser = userService.createUser(user);
		System.out.println("Service Test - Saved User: " + savedUser.getEmail());
	}
}