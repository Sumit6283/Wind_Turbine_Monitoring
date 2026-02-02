package com.greenko.wind_turbine_monitoring.dto;

import java.time.LocalDateTime;

public record TelementaryDto(
        String turbineId,
        Double power,
        Double temperature,
        Double windSpeed,
        LocalDateTime timeStamp) {
}
