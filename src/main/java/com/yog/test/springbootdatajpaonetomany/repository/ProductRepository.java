package com.yog.test.springbootdatajpaonetomany.repository;

import com.yog.test.springbootdatajpaonetomany.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;


public interface ProductRepository extends JpaRepository<Product, Integer> {

}

