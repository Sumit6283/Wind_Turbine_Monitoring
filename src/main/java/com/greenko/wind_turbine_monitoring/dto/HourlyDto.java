package com.greenko.wind_turbine_monitoring.dto;

import java.time.LocalDateTime;

public record HourlyDto(
        String turbineId,
        LocalDateTime hour,
        Double AvgPower,
        Double avgTemperature,
        Boolean anomaly) {
}
