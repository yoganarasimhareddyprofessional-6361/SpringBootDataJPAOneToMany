package com.yog.test.springbootdatajpaonetomany.repository;

import com.yog.test.springbootdatajpaonetomany.entity.Model;
import org.springframework.data.jpa.repository.JpaRepository;


public interface ModelRepository extends JpaRepository<Model, Integer> {

}