package com.example.demo;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.example.demo.model.Category;
import com.example.demo.repository.CategoryRepository;

@Component
public class DataInitializer implements CommandLineRunner {

    private final CategoryRepository categoryRepository;

    public DataInitializer(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    @Override
    public void run(String... args) {
        if (categoryRepository.count() == 0) {
            Category is = new Category(); is.setName("İş"); is.setColor("#007bff");
            Category kisisel = new Category(); kisisel.setName("Kişisel"); kisisel.setColor("#28a745");
            Category acil = new Category(); acil.setName("Acil"); acil.setColor("#dc3545");
            
            categoryRepository.save(is);
            categoryRepository.save(kisisel);
            categoryRepository.save(acil);
        }
    }
}
