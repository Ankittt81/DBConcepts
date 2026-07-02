package com.smartcart.databaseconcept.inheritance.SingleTable;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity(name = "st_instructors")
@DiscriminatorValue(value = "ins")
public class Instructor extends User {
    private Double ratings;
    private String batch;
}
