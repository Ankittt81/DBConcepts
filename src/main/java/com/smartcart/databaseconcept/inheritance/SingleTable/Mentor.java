package com.smartcart.databaseconcept.inheritance.SingleTable;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity(name="st_mentors")
@DiscriminatorValue(value = "men")
public class Mentor extends User {
    private String company;
    private Integer numberOfSession;
}
