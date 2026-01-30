package com.isnov.lab_dev_spring_boot.entities;

import com.isnov.lab_dev_spring_boot.enums.ReportStatus;
import com.isnov.lab_dev_spring_boot.enums.ReportType;
import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "report")
public class Report {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private ReportType type;
    private String description;
    private ReportStatus status;
    private double latitude;
    private double longitude;
    @Column(name = "date")
    private LocalDate createdAt;
    @ManyToOne
    private User user;

}
