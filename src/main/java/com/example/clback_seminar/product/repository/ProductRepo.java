package com.example.clback_seminar.product.repository;

import com.example.clback_seminar.product.entitiy.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepo extends JpaRepository<Product,Long> {
    List<Product> findByColor(String color);

    Integer countByColor(String red);
}
