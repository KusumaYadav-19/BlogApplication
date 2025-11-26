package com.BlogApplication.controller;

import com.BlogApplication.DTO.CategoryDto;
import com.BlogApplication.entities.Category;
import com.BlogApplication.payload.ResponseBuilder;
import com.BlogApplication.service.CategoryService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*", allowedHeaders = "*")
@RestController
@RequestMapping("/api/v1/categories")
public class CategoryController {

    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @PostMapping("/create")
    public ResponseEntity<?> createCategory(@Valid @RequestBody CategoryDto categoryDto) {
        try {
            Category createdCategory = categoryService.createCategory(categoryDto);
            return ResponseBuilder.success(
                    createdCategory,
                    "Category created successfully"
            );
        } catch (Exception e) {
            return ResponseBuilder.error(
                    "Something went wrong while creating category: " + e.getMessage(),
                    HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }

    @GetMapping("/all")
    public ResponseEntity<?> getAllCategories() {
        try {
            List<Category> categories = categoryService.getAllCategories();
            return ResponseBuilder.success(
                    categories,
                    "Categories retrieved successfully"
            );
        } catch (Exception e) {
            return ResponseBuilder.error(
                    "Something went wrong while retrieving categories: " + e.getMessage(),
                    HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getCategoryById(@PathVariable Integer id) {
        try {
            Category category = categoryService.getCategoryById(id);
            if (category == null) {
                return ResponseBuilder.error(
                        "Category not found with id: " + id,
                        HttpStatus.NOT_FOUND
                );
            }
            return ResponseBuilder.success(
                    category,
                    "Category retrieved successfully"
            );
        } catch (Exception e) {
            return ResponseBuilder.error(
                    "Something went wrong while retrieving category: " + e.getMessage(),
                    HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateCategory(@PathVariable Integer id, @Valid @RequestBody CategoryDto categoryDto) {
        try {
            Category updatedCategory = categoryService.updateCategory(categoryDto, id);
            if (updatedCategory == null) {
                return ResponseBuilder.error(
                        "Category not found with id: " + id,
                        HttpStatus.NOT_FOUND
                );
            }
            return ResponseBuilder.success(
                    updatedCategory,
                    "Category updated successfully"
            );
        } catch (Exception e) {
            return ResponseBuilder.error(
                    "Something went wrong while updating category: " + e.getMessage(),
                    HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteCategory(@PathVariable Integer id) {
        try {
            boolean deleted = categoryService.deleteCategory(id);
            if (!deleted) {
                return ResponseBuilder.error(
                        "Category not found with id: " + id,
                        HttpStatus.NOT_FOUND
                );
            }
            return ResponseBuilder.success(
                    null,
                    "Category deleted successfully"
            );
        } catch (Exception e) {
            return ResponseBuilder.error(
                    "Something went wrong while deleting category: " + e.getMessage(),
                    HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }
}

