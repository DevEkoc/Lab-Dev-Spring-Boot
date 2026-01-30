package com.isnov.lab_dev_spring_boot.entities;

import com.isnov.lab_dev_spring_boot.dto.ReportDto;
import com.isnov.lab_dev_spring_boot.enums.ReportStatus;
import com.isnov.lab_dev_spring_boot.enums.ReportType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

@Entity
@Table(name = "report")
@Getter
@Setter
public class Report {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private ReportType type;

    @Column(nullable = false)
    private String description;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private ReportStatus status;

    @Column(nullable = false)
    private double latitude;

    @Column(nullable = false)
    private double longitude;

    @Column(name = "date", nullable = false)
    private Instant createdAt;

    @ManyToOne
    @JoinColumn(nullable = false)
    private User user;

    public ReportDto reportDto() {
        ReportDto reportDto = new ReportDto();
        reportDto.setId(id);
        reportDto.setType(type);
        reportDto.setDescription(description);
        reportDto.setStatus(status);
        reportDto.setLatitude(latitude);
        reportDto.setLongitude(longitude);
        reportDto.setCreatedAt(createdAt);
        reportDto.setUserId(user.getId());
        reportDto.setUserName(user.getName());
        return reportDto;
    }

}
