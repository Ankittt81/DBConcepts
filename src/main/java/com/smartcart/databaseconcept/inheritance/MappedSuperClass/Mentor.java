package com.smartcart.databaseconcept.inheritance.MappedSuperClass;

import jakarta.persistence.Entity;
import jakarta.persistence.PrimaryKeyJoinColumn;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity(name="msc_mentors")
public class Mentor extends User {
    private String company;
    private Integer numberOfSession;
}
