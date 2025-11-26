package com.BlogApplication.service;

import com.BlogApplication.DTO.CategoryDto;
import com.BlogApplication.Repo.CategoryRepo;
import com.BlogApplication.entities.Category;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {
    private final CategoryRepo categoryRepo;

    public CategoryService(CategoryRepo categoryRepo) {
        this.categoryRepo = categoryRepo;
    }

    public Category createCategory(CategoryDto categoryDto) {
        Category category = new Category();
        category.setTitle(categoryDto.getTitle());
        category.setDescription(categoryDto.getDescription());
        return categoryRepo.save(category);
    }

    public List<Category> getAllCategories() {
        return categoryRepo.findAll();
    }

    public Category getCategoryById(Integer id) {
        return categoryRepo.findById(id).orElse(null);
    }

    public Category updateCategory(CategoryDto categoryDto, Integer id) {
        Category existingCategory = categoryRepo.findById(id).orElse(null);

        if (existingCategory == null) {
            return null;
        }

        if (categoryDto.getTitle() != null && !categoryDto.getTitle().isBlank()) {
            existingCategory.setTitle(categoryDto.getTitle());
        }
        if (categoryDto.getDescription() != null) {
            existingCategory.setDescription(categoryDto.getDescription());
        }

        return categoryRepo.save(existingCategory);
    }

    public boolean deleteCategory(Integer id) {
        if (categoryRepo.existsById(id)) {
            categoryRepo.deleteById(id);
            return true;
        }
        return false;
    }
}

