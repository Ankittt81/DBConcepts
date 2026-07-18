package com.smartcart.databaseconcept.JpaQueries.demos;

import com.smartcart.databaseconcept.JpaQueries.repositories.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class JPQLQuery {
    @Autowired
    ProductRepository productRepository;
    public  void run(){
        productRepository.getAllProducts()
                .forEach(System.out::println);

        productRepository.getProductsGreaterThan(50000.0)
                .forEach(System.out::println);

        productRepository.getProductsByCategory("Laptop")
                .forEach(System.out::println);

        System.out.println(productRepository.countActiveProducts());
    }
}
