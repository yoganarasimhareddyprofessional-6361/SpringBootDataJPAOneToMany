package com.yog.test.springbootdatajpaonetomany.runner;

import com.yog.test.springbootdatajpaonetomany.entity.Model;
import com.yog.test.springbootdatajpaonetomany.entity.Product;
import com.yog.test.springbootdatajpaonetomany.repository.ModelRepository;
import com.yog.test.springbootdatajpaonetomany.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.HashSet;
import java.util.Set;


@Component
public class TestDataInsertRunner implements CommandLineRunner {

    @Autowired
    private ModelRepository mrepo;

    @Autowired
    private ProductRepository prepo;

    public void run(String... args) throws Exception {
        Model m1 = new Model(1051, "MINI");
        Model m2 = new Model(1052, "MICRO");

        mrepo.save(m1);
        mrepo.save(m2);

        Set<Model> set = new HashSet<>();
        set.add(m1);
        set.add(m2);

        Product p1 = new Product(10, "SAMSUNG LAPTOP", set);
        prepo.save(p1);
    }

}