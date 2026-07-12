package com.smartcart.databaseconcept.JpaQueries.models;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "products")
public class Product extends BaseModel{
    @Column(name = "product_name")
    private String name;
    private Double price;
    private Integer stock;
    private String brand;
    private boolean active;
    @ManyToOne
    @JoinColumn(name = "category_id")
    @lombok.ToString.Exclude
    @JsonManagedReference
    private Category category;
}

/*
Entity-Marks a class as a database table.
Table-Specifies the table name and table-level configuration.
Column-Maps a field to a database column and allows column customization.
ManyToOne-Many records are associated with one parent record.
JoinColumn-Specifies the foreign key column.
 */


