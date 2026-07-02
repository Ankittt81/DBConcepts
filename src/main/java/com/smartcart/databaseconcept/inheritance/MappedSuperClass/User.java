package com.smartcart.databaseconcept.inheritance.MappedSuperClass;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@MappedSuperclass
public class User {
    @Id
    private UUID id;
    private String email;
    private String name;
}
