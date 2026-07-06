package com.smartcart.databaseconcept.JpaQueries.demos;

import com.smartcart.databaseconcept.JpaQueries.models.Category;
import com.smartcart.databaseconcept.JpaQueries.models.Product;
import com.smartcart.databaseconcept.JpaQueries.repositories.CategoryRepository;
import com.smartcart.databaseconcept.JpaQueries.repositories.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.Scanner;

@Component
public class BuiltinQuery implements CommandLineRunner {
    private CategoryRepository categoryRepository;
    private ProductRepository productRepository;

    public BuiltinQuery(CategoryRepository categoryRepository, ProductRepository productRepository) {
        this.categoryRepository = categoryRepository;
        this.productRepository = productRepository;
    }
    public void run(){
        Scanner sc = new Scanner(System.in);
        int choice=sc.nextInt();
        if(choice==1){
//            Category smartWatch = new Category();
//            smartWatch.setName("Smart Watch");
//            categoryRepository.save(smartWatch);
//
//            Product product = new Product();
//            product.setId(15L);
//            product.setName("Apple Watch Series 11");
//            product.setPrice(49999.0);
//            product.setStock(15);
//            product.setBrand("Apple");
//            product.setActive(true);
//            product.setCategory(smartWatch);
//            productRepository.save(product);
//
//            Category category=categoryRepository.findById(smartWatch.getId()).get();
//            System.out.println("Category: "+ category.getId()+ " "+category.getName());

            Optional<Product> product1=productRepository.findById(19L);
            if(product1.isPresent()){
                System.out.println(product1.get().getId()+" "+product1.get().getName()+" "+product1.get().getPrice()+" "+product1.get().getBrand()+" "+product1.get().getCategory().getId());
            }

            productRepository.deleteById(19L);
            boolean found=productRepository.existsById(19L);
            if(found) System.out.println("Product exists");
            else System.out.println("Product not found");

            System.out.println(productRepository.count());
        }
    }

    @Override
    public void run(String... args) throws Exception {
        run();
    }
}
