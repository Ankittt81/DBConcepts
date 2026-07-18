package com.smartcart.databaseconcept.JpaQueries.demos;

import com.smartcart.databaseconcept.JpaQueries.repositories.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class NativeQuery {
    @Autowired
    private ProductRepository productRepository;

    public void run(){
        productRepository.getProductsGreaterThanNative(50000.0)
                .forEach(System.out::println);

        productRepository.getProductsByCategoryNative("Laptop")
                .forEach(System.out::println);

        productRepository.countProductsByBrandNative()
                .forEach(row ->
                        System.out.println(row[0] + " : " + row[1]));
    }
}
