package com.smartcart.databaseconcept.JpaQueries.repositories;

import com.smartcart.databaseconcept.JpaQueries.models.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product,Long> {
}
