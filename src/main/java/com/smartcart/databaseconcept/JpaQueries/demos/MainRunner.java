package com.smartcart.databaseconcept.JpaQueries.demos;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Scanner;

@Component
public class MainRunner implements CommandLineRunner {
    @Autowired
    private BuiltinQuery builtinQuery;
    @Autowired
    private DerivedQuery derivedQuery;
    @Autowired
    private JPQLQuery  jpqlQuery;
    @Autowired
    private NativeQuery  nativeQuery;

    @Override
    public void run(String... args) throws Exception {
        Scanner sc = new Scanner(System.in);
        System.out.println("1. Built-in Queries\n" +
                "2. Derived Queries\n" +
                "3. JPQL\n" +
                "4. Native Queries\n" +
                "5. Exit"
        );
        int choice=sc.nextInt();
        switch (choice) {
            case 1: builtinQuery.run(); break;
            case 2: derivedQuery.run(); break;
            case 3: jpqlQuery.run(); break;
            case 4: nativeQuery.run(); break;
            case 5: System.exit(0);
        }
    }
}
