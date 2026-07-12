package com.smartcart.databaseconcept.JpaQueries.models;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Entity
public class Category extends BaseModel{
    private String name;
    @OneToMany(mappedBy = "category",cascade = CascadeType.ALL)
    @JsonBackReference
    private List<Product> products;
}

/*
cascade-Automatically applies all parent operations to child entities.
mappedBy-Indicates that the relationship is owned by the other entity.
This "category" is the field name inside the Product class.
"This relationship is mapped by the field named category in the Product entity."
 */
