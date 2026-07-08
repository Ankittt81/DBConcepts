package com.smartcart.databaseconcept.JpaQueries.repositories;

import com.smartcart.databaseconcept.JpaQueries.models.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product,Long> {

    Optional<Product> findByName(String name);
    List<Product> findByBrand(String brand);
    List<Product> findByPriceGreaterThan(Double priceIsGreaterThan);
    List<Product> findByPriceBetween(Double priceAfter, Double priceBefore);
    List<Product> findByNameContaining(String name);
    List<Product> findByBrandAndActive(String brand, boolean active);
    List<Product> findByOrderByPriceDesc();
    List<Product> findTop3ByOrderByPriceDesc();
    boolean existsByName(String name);
    List<Product> findByCategoryName(String categoryName);
}
