
package com.campusloop.config;

import com.campusloop.entity.Category;
import com.campusloop.repository.CategoryRepository;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class CategorySeeder implements CommandLineRunner {

    private final CategoryRepository categoryRepository;

    public CategorySeeder(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    @Override
    public void run(String... args) {

        addCategory("Books & Study Materials",
                "Textbooks, notes and reference books");

        addCategory("Electronics",
                "Laptops, calculators and electronic devices");

        addCategory("Hostel Essentials",
                "Buckets, mattresses and hostel accessories");

        addCategory("Clothing & Accessories",
                "Clothes, bags and fashion accessories");

        addCategory("Sports & Fitness",
                "Sports equipment and fitness accessories");

        addCategory("Stationery",
                "Pens, notebooks and stationery items");

        addCategory("Lab & Academic Equipment",
                "Lab coats, drawing tools and academic equipment");

        addCategory("Cycles & Transportation",
                "Bicycles and related accessories");

        addCategory("Other",
                "Other campus marketplace items");
    }

    private void addCategory(String name, String description) {

        if (!categoryRepository.existsByCategoryName(name)) {
            categoryRepository.save(
                new Category(name, description)
            );
        }
    }
}
