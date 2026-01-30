package com.isnov.lab_dev_spring_boot.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "usr")
public class User {

    @Id
    @GeneratedValue
    private Integer id;
    private String name;
    private String email;
    @ManyToOne
    private City city;
}
