package com.greenko.wind_turbine_monitoring.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
public class HourlyData {
    @Id
    private String Id;

    private String turbineId;
    private LocalDateTime hour;
    private Double AvgPower;
    private Double avgTemperature;
    private Boolean anomaly;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "turbineId", referencedColumnName = "turbineId", insertable = false, updatable = false)
    private TurbineMaster turbineMaster;

}
