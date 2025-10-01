package com.yog.test.springbootdatajpaonetomany.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "prodtab")
public class Product {
    @Id
    @Column(name = "pid")
    private Integer prodId;
    @Column(name = "pcode")
    private String prodCode;

    @OneToMany
    @JoinColumn(name = "pidFk")
    private Set<Model> mob;//HAS-A
}