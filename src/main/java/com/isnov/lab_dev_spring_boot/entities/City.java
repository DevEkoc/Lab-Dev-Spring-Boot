package com.isnov.lab_dev_spring_boot.entities;

import com.isnov.lab_dev_spring_boot.dto.CityDto;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "city")
@Getter @Setter
public class City {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(unique = true, nullable = false)
    private String name;

    public CityDto cityDto() {
        CityDto cityDto = new CityDto();
        cityDto.setId(this.id);
        cityDto.setName(this.name);
        return cityDto;
    }
}
