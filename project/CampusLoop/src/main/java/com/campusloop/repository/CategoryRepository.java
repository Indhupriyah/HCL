package com.campusloop.repository;

import com.campusloop.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository
        extends JpaRepository<Category, Long> {

    boolean existsByCategoryName(String categoryName);
}