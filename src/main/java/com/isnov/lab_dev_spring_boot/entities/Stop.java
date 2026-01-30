package com.isnov.lab_dev_spring_boot.entities;

import com.isnov.lab_dev_spring_boot.dto.StopDto;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "stop")
@Getter
@Setter
public class Stop {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private double latitude;

    @Column(nullable = false)
    private double longitude;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(nullable = false)
    private City city;

    public StopDto stopDto() {
        StopDto stopDto = new StopDto();
        stopDto.setId(id);
        stopDto.setName(name);
        stopDto.setLatitude(latitude);
        stopDto.setLongitude(longitude);
        stopDto.setCityId(city.getId());
        stopDto.setCityName(city.getName());
        return stopDto;
    }
}
