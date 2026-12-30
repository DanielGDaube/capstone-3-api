package org.yearup.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.yearup.models.Product;
import org.yearup.repository.ProductRepository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;
    private ProductService productService;

    @BeforeEach
    void setUp() {
        productService = new ProductService(productRepository);
    }

    @Test
    void search_withMaxPriceAndMinPrice_sizeShouldBe2(){
        // Arrange
        Product product1 = new Product(1, "Smartphone", new BigDecimal("499.99"), 1, "A powerful and feature-rich smartphone for all your communication needs.", "smartphone.jpg", 50, false, "Black");
        Product product2 = new Product(2,"Laptop", new BigDecimal("899.99"), 1, "A high-performance laptop for work and entertainment.", "laptop.jpg", 30, false, "Gray");
        Product product3 = new Product(3,"Headphones", new BigDecimal("99.99"), 1, "Immerse yourself in music with these high-quality headphones.", "headphones.jpg", 100, true, "White");
        Product product4 = new Product(4,"Men's T-Shirt", new BigDecimal("29.99"), 2, "A comfortable and stylish t-shirt for everyday wear.", "mens-tshirt.jpg", 50, true, "Charcoal");
        when(productRepository.findAll()).thenReturn(List.of(product1, product2, product3, product4));

        // Act
        List<Product> actual = productService.search(null,new BigDecimal("40.00"), new BigDecimal("600.00"),null,null);

        // Assert
        assertEquals(2, actual.size());
    }

    @Test
    void search_withNullValues_sizeShouldBe4(){
        // Arrange
        Product product1 = new Product(1, "Smartphone", new BigDecimal("499.99"), 1, "A powerful and feature-rich smartphone for all your communication needs.", "smartphone.jpg", 50, false, "Black");
        Product product2 = new Product(2,"Laptop", new BigDecimal("899.99"), 1, "A high-performance laptop for work and entertainment.", "laptop.jpg", 30, false, "Gray");
        Product product3 = new Product(3,"Headphones", new BigDecimal("99.99"), 1, "Immerse yourself in music with these high-quality headphones.", "headphones.jpg", 100, true, "White");
        Product product4 = new Product(4,"Men's T-Shirt", new BigDecimal("29.99"), 2, "A comfortable and stylish t-shirt for everyday wear.", "mens-tshirt.jpg", 50, true, "Charcoal");
        when(productRepository.findAll()).thenReturn(List.of(product1, product2, product3, product4));

        // Act
        List<Product> actual = productService.search(null,null, null,null,null);

        // Assert
        assertEquals(4, actual.size());
    }

    @Test
    void update_productWithNewValues_originalProductValuesChange(){
        // Arrange
        Product smartphone = new Product(1, "Smartphone", new BigDecimal("499.99"), 1, "A powerful and feature-rich smartphone for all your communication needs.", "smartphone.jpg", 50, false, "Black");
        Product updated = new Product(1, "Smartphone", new BigDecimal("300.00"), 1, "A powerful and feature-rich smartphone for all your communication needs.", "smartphone.jpg", 20, false, "Black");
        when(productRepository.findById(1)).thenReturn(Optional.of(smartphone));

        // Act
        productService.update(1,updated);

        // Assert
        assertEquals(new BigDecimal("300.00"), smartphone.getPrice());
        assertEquals(20, smartphone.getStock());

    }

    @Test
    void getById_ExistingId_ReturnsProducts() {
        // Arrange
        Product smartphone = new Product(1, "Smartphone", new BigDecimal("499.99"), 1, "A powerful and feature-rich smartphone for all your communication needs.", "smartphone.jpg", 50, false, "Black");
        when(productRepository.findById(1)).thenReturn(Optional.of(smartphone));

        // Act
        Product actual = productService.getById(1);

        // Assert
        assertEquals("Smartphone", actual.getName());
    }

    @Test
    void getById_UnknownId_ReturnsNull() {
        // Arrange
        when(productRepository.findById(999)).thenReturn(Optional.empty());

        // Act
        Product actual = productService.getById(999);

        // Assert
        assertNull(actual);
    }
}
