package com.isnov.lab_dev_spring_boot.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "stop")
public class Stop {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String name;

    private double latitude;

    private double longitude;

    @ManyToOne(fetch = FetchType.LAZY)
    private City city;
}
