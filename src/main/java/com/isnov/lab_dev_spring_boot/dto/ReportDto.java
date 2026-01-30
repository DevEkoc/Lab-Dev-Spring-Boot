package com.isnov.lab_dev_spring_boot.dto;

import com.isnov.lab_dev_spring_boot.enums.ReportStatus;
import com.isnov.lab_dev_spring_boot.enums.ReportType;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

@Getter
@Setter
public class ReportDto {
    private Integer id;

    @Enumerated(EnumType.STRING)
    private ReportType type;

    private String description;

    @Enumerated(EnumType.STRING)
    private ReportStatus status;

    private double latitude;
    private double longitude;
    private Instant createdAt;
    private Integer userId;
    private String userName;
}
