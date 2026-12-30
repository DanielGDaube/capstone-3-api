package org.yearup.controllers;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;

import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.yearup.models.Category;
import org.yearup.models.Product;

import org.yearup.service.CategoryService;
import org.yearup.service.ProductService;
import tools.jackson.databind.ObjectMapper;

import java.math.BigDecimal;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(CategoriesController.class)
public class CategoriesControllerTest {

    @Autowired
    private MockMvc mockMvc;
    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private CategoryService categoryService;
    @MockitoBean
    private ProductService productService;

    @Test
    void getById_ExistingId_Returns200WithCategory() throws Exception {
        // Arrange
        Category electronics = new Category(1, "Electronics", "Explore the latest gadgets and electronic devices.");
        when(categoryService.getById(1)).thenReturn(electronics);

        // Act and Assert
        mockMvc.perform(get("/categories/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Electronics"));
    }

    @Test
    void getProductsById_ExistingId_ReturnsAllProductsInCategory() throws Exception {
        // Arrange
        Product product1 = new Product(1, "Smartphone", new BigDecimal("499.99"), 1, "A powerful and feature-rich smartphone for all your communication needs.", "smartphone.jpg", 50, false, "Black");
        Product product2 = new Product(2,"Laptop", new BigDecimal("899.99"), 1, "A high-performance laptop for work and entertainment.", "laptop.jpg", 30, false, "Gray");
        when(productService.listByCategoryId(1)).thenReturn(List.of(product1,product2));

        // Act and Assert
        mockMvc.perform(get("/categories/1/products"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.[0].name").value("Smartphone"))
                .andExpect(jsonPath("$.[1].name").value("Laptop"));

    }

    @Test
    void addCategory_NewCategory_Returns201() throws Exception {
        // Arrange
        Category electronics = new Category(1, "Electronics", "Explore the latest gadgets and electronic devices.");
        when(categoryService.create(any(Category.class))).thenReturn(electronics);

        String requestBody = objectMapper.writeValueAsString(electronics);

        // Act and Assert
        mockMvc.perform(post("/categories").contentType("application/json").content(requestBody))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("Electronics"));
    }

    @Test
    void updateCategory_UpdatedCategory_Returns200() throws Exception {
        // Arrange
        Category electronics = new Category(1, "Electronics", "Explore the latest gadgets and electronic devices.");
        when(categoryService.update(eq(1), any(Category.class))).thenReturn(electronics);

        String requestBody = objectMapper.writeValueAsString(electronics);

        // Act and Assert
        mockMvc.perform(put("/categories/1").contentType("application/json").content(requestBody))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Electronics"));
    }

    @Test
    void deleteCategory() throws Exception {
        // Arrange
        when(categoryService.delete(1)).thenReturn(true);

        // Act and Assert
        mockMvc.perform(delete("/categories/1"))
                .andExpect(status().isNoContent());
    }
}
