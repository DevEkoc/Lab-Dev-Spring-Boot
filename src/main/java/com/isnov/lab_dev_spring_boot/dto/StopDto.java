package com.isnov.lab_dev_spring_boot.dto;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class StopDto {
    private Integer id;
    private String name;
    private double latitude;
    private double longitude;
    private Integer cityId;
    private String cityName;
}
