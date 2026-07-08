package com.smartcart.databaseconcept.JpaQueries.demos;

import com.smartcart.databaseconcept.JpaQueries.models.Product;
import com.smartcart.databaseconcept.JpaQueries.repositories.CategoryRepository;
import com.smartcart.databaseconcept.JpaQueries.repositories.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.Scanner;

@Component
public class DerivedQuery {
    private CategoryRepository categoryRepository;
    private ProductRepository productRepository;
    public DerivedQuery(CategoryRepository categoryRepository, ProductRepository productRepository) {
        this.categoryRepository = categoryRepository;
        this.productRepository = productRepository;
    }
    public void run(){
            // 1. findByName()
            System.out.println("===== findByName =====");
            System.out.println(productRepository.findByName("Dell Inspiron 15").get());
            // 2. findByBrand()
            System.out.println("===== findByBrand =====");
            productRepository.findByBrand("Apple").forEach(System.out::println);
            // 3. findByPriceGreaterThan()
            System.out.println("\n===== findByPriceGreaterThan =====");
            productRepository.findByPriceGreaterThan(50000.0).forEach(System.out::println);
            // 4. findByPriceBetween()
            System.out.println("\n===== findByPriceBetween =====");
            productRepository.findByPriceBetween(20000.0, 70000.0).forEach(System.out::println);
            // 5. findByNameContaining()
            System.out.println("\n===== findByNameContaining =====");
            productRepository.findByNameContaining("Sony").forEach(System.out::println);
            // 6. findByBrandAndActive()
            System.out.println("\n===== findByBrandAndActive =====");
            productRepository.findByBrandAndActive("Samsung", true).forEach(System.out::println);
            // 7. findByOrderByPriceDesc()
            System.out.println("\n===== findByOrderByPriceDesc =====");
            productRepository.findByOrderByPriceDesc().forEach(System.out::println);
            // 8. findTop3ByOrderByPriceDesc()
            System.out.println("\n===== findTop3ByOrderByPriceDesc =====");
            productRepository.findTop3ByOrderByPriceDesc().forEach(System.out::println);
            // 9. existsByName()
            System.out.println("\n===== existsByName =====");
            System.out.println(productRepository.existsByName("Apple Watch Series 11"));
            // 10. findByCategoryName()
            System.out.println("\n===== findByCategoryName =====");
            productRepository.findByCategoryName("Laptop").forEach(System.out::println);
    }

}
