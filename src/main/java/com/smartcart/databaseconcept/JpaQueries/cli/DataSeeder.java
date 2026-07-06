package com.smartcart.databaseconcept.JpaQueries.cli;

import com.smartcart.databaseconcept.JpaQueries.models.Category;
import com.smartcart.databaseconcept.JpaQueries.models.Product;
import com.smartcart.databaseconcept.JpaQueries.repositories.CategoryRepository;
import com.smartcart.databaseconcept.JpaQueries.repositories.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DataSeeder implements CommandLineRunner {

    private final CategoryRepository categoryRepository;
    private final ProductRepository productRepository;

    public DataSeeder(CategoryRepository categoryRepository,
                      ProductRepository productRepository) {
        this.categoryRepository = categoryRepository;
        this.productRepository = productRepository;
    }

    @Override
    public void run(String... args) {

        // Prevent duplicate insertion
        if (categoryRepository.count() > 0) {
            return;
        }

        // ==========================
        // Categories
        // ==========================

        Category laptop = new Category();
        laptop.setName("Laptop");

        Category mobile = new Category();
        mobile.setName("Mobile");

        Category accessories = new Category();
        accessories.setName("Accessories");

        Category monitor = new Category();
        monitor.setName("Monitor");

        categoryRepository.saveAll(
                List.of(laptop, mobile, accessories, monitor)
        );

        // ==========================
        // Products
        // ==========================

        Product p1 = createProduct("Dell Inspiron 15", 55000.0, 12,
                "Dell", true, laptop);

        Product p2 = createProduct("HP Pavilion", 62000.0, 8,
                "HP", true, laptop);

        Product p3 = createProduct("MacBook Air M4", 98000.0, 5,
                "Apple", true, laptop);

        Product p4 = createProduct("Lenovo IdeaPad", 48000.0, 10,
                "Lenovo", true, laptop);

        Product p5 = createProduct("iPhone 16", 85000.0, 7,
                "Apple", true, mobile);

        Product p6 = createProduct("Galaxy S26", 72000.0, 9,
                "Samsung", true, mobile);

        Product p7 = createProduct("OnePlus 15", 48000.0, 15,
                "OnePlus", true, mobile);

        Product p8 = createProduct("Redmi Note 16", 18000.0, 20,
                "Xiaomi", true, mobile);

        Product p9 = createProduct("Logitech Mouse", 1200.0, 50,
                "Logitech", true, accessories);

        Product p10 = createProduct("Logitech Keyboard", 2200.0, 40,
                "Logitech", true, accessories);

        Product p11 = createProduct("Sony Headphones", 4500.0, 18,
                "Sony", true, accessories);

        Product p12 = createProduct("Dell Monitor 24", 14000.0, 11,
                "Dell", true, monitor);

        Product p13 = createProduct("LG UltraWide", 28000.0, 6,
                "LG", true, monitor);

        Product p14 = createProduct("Samsung Monitor", 16000.0, 13,
                "Samsung", false, monitor);

        productRepository.saveAll(List.of(
                p1, p2, p3, p4,
                p5, p6, p7, p8,
                p9, p10, p11,
                p12, p13, p14
        ));

        System.out.println("Sample Data Inserted Successfully...");
    }

    private Product createProduct(String name,
                                  Double price,
                                  Integer stock,
                                  String brand,
                                  boolean active,
                                  Category category) {

        Product product = new Product();

        product.setName(name);
        product.setPrice(price);
        product.setStock(stock);
        product.setBrand(brand);
        product.setActive(active);
        product.setCategory(category);

        return product;
    }
}