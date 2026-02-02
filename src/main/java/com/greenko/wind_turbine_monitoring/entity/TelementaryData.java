package com.greenko.wind_turbine_monitoring.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
public class TelementaryData {

    @Id
    private String Id;

    private String turbineId;
    private Double power;
    private Double temperature;
    private Double windSpeed;
    private LocalDateTime timeStamp;


}
