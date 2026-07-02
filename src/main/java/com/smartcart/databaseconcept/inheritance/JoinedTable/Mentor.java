package com.smartcart.databaseconcept.inheritance.JoinedTable;

import jakarta.persistence.Entity;
import jakarta.persistence.PrimaryKeyJoinColumn;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity(name="jt_mentors")
@PrimaryKeyJoinColumn(name = "men_id")
public class Mentor extends User{
    private String company;
    private Integer numberOfSession;
}
