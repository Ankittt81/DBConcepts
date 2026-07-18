package com.smartcart.databaseconcept.JpaQueries.repositories;

import com.smartcart.databaseconcept.JpaQueries.models.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product,Long> {
    //Built-in Queries
    Product save(Product product);
    @Override
    Optional<Product> findById(Long aLong);
    @Override
    void deleteById(Long aLong);
    @Override
    boolean existsById(Long aLong);

    //Derived Queries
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

    //JPQL Queries
    @Query("""
             SELECT p
             FROM Product p
     """)
    List<Product> getAllProducts();

    @Query("""
SELECT p
FROM Product p
WHERE p.price > :price
""")
    List<Product> getProductsGreaterThan(@Param("price") Double price);

    @Query("""
SELECT p
FROM Product p
JOIN p.category c
WHERE c.name = :category
""")
    List<Product> getProductsByCategory( String category);

    @Query("""
SELECT COUNT(p)
FROM Product p
WHERE p.active = true
""")
    Long countActiveProducts();

//@Param is not necessary
    //Native
    @Query(value = """
SELECT *
FROM products
WHERE price > :price
""", nativeQuery = true)
    List<Product> getProductsGreaterThanNative( Double price);

    @Query(value = """
SELECT p.*
FROM products p
JOIN category c
ON p.category_id = c.id
WHERE c.name = :category
""", nativeQuery = true)
    List<Product> getProductsByCategoryNative(@Param("category") String category);

    @Query(value = """
SELECT brand, COUNT(*)
FROM products
GROUP BY brand
""", nativeQuery = true)
    List<Object[]> countProductsByBrandNative();

    //Pageable
    Page<Product> findByName(String name, Pageable pageable);
}
