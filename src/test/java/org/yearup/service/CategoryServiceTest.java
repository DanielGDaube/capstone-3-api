package org.yearup.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.yearup.models.Category;
import org.yearup.repository.CategoryRepository;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class CategoryServiceTest {

    @Mock
    private CategoryRepository categoryRepository;
    private CategoryService categoryService;

    @BeforeEach
    void setUp() {
        categoryService = new CategoryService(categoryRepository);
    }

    @Test
    void getById_ExistingId_ReturnsCategories() {
        // Arrange
        Category electronics = new Category(1, "Electronics", "Explore the latest gadgets and electronic devices.");
        when(categoryRepository.findById(1)).thenReturn(Optional.of(electronics));

        // Act
        Category actual = categoryService.getById(1);

        // Assert
        assertEquals("Electronics", actual.getName());
    }

    @Test
    void getById_UnknownId_ReturnsNull() {
        // Arrange
        when(categoryRepository.findById(999)).thenReturn(Optional.empty());

        // Act
        Category actual = categoryService.getById(999);

        // Assert
        assertNull(actual);
    }

    @Test
    void create_DuplicateName_ReturnsNullAndSavesNothing() {
        // Arrange
        Category copy = new Category(0, "Electronics", "Explore the latest gadgets and electronic devices.");
        when(categoryRepository.existsByName("Electronics")).thenReturn(true);

        // Act
        Category actual = categoryService.create(copy);

        // Assert
        assertNull(actual);
        verify(categoryRepository, never()).save(any(Category.class));
    }
}
