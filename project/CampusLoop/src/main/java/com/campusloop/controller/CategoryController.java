
package com.campusloop.controller;

import com.campusloop.entity.Category;
import com.campusloop.repository.CategoryRepository;

import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Sort;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {

    private final CategoryRepository categoryRepository;

    public CategoryController(
            CategoryRepository categoryRepository) {

        this.categoryRepository = categoryRepository;
    }

    @GetMapping
    public List<Category> getCategories() {

        return categoryRepository.findAll(
            Sort.by("categoryName").ascending()
        );
    }
}

