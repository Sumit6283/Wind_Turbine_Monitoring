package com.greenko.wind_turbine_monitoring.dto;

public record TurbineMasterDto(
        String region,
        String farm,
        Double capacity) {
}
