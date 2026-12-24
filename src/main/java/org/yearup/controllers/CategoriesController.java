package org.yearup.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.yearup.models.Category;
import org.yearup.models.Product;
import org.yearup.service.CategoryService;
import org.yearup.service.ProductService;

import java.util.List;

// Receives every request for /categories and decides the answer.
@RestController
@RequestMapping("/categories")
@CrossOrigin
public class CategoriesController
{
    private CategoryService categoryService;
    private ProductService productService;

    // constructor that injects the categoryService and productService
    public CategoriesController(CategoryService categoryService, ProductService productService) {
        this.categoryService = categoryService;
        this.productService = productService;
    }

    @GetMapping
    public List<Category> getAll()
    {
        // find and return all categories
        return categoryService.getAllCategories();
    }

    @GetMapping("/{id}")
    public Category getById(@PathVariable int id)
    {
        // get the category by id
        if (id < 1){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid request with id " + id);
        }

        Category category = categoryService.getById(id);

        if (category == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No category with id " + id);
        }

        return category;
    }

    @GetMapping("/{categoryId}/products")
    public List<Product> getProductsById(@PathVariable int categoryId)
    {
        // get a list of product by categoryId
        if (categoryId < 1){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid request with id " + categoryId);
        }

        List<Product> products = productService.listByCategoryId(categoryId);

        if (products == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No products with category id " + categoryId);
        }

        return products;
    }

    @PostMapping
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<Category> addCategory(@RequestBody Category category)
    {
        // insert the category and return it with status 201 Created
        try {
            Category saved = categoryService.create(category);

            if (saved == null){
                throw new ResponseStatusException(HttpStatus.CONFLICT, category.getName() + " already present in database");
            }
            if (saved.getName().isBlank()){
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "A name is required");
            }

            return ResponseEntity.status(HttpStatus.CREATED).body(saved);

        }catch (IllegalArgumentException e){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, e.getMessage());
        }
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public Category updateCategory(@PathVariable int id, @RequestBody Category category)
    {
        // update the category by id and return the updated category (200 OK)
        Category updated = categoryService.update(id, category);
        if (updated == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No category with id " + id);
        }
        return updated;
    }


    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<Void> deleteCategory(@PathVariable int id)
    {
        // delete the category by id and return status 204 No Content
        if (categoryService.getById(id) == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No category with id " + id);
        }
        categoryService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
