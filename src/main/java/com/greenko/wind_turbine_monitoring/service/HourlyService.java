package com.greenko.wind_turbine_monitoring.service;

import com.greenko.wind_turbine_monitoring.entity.HourlyData;
import com.greenko.wind_turbine_monitoring.entity.TelementaryData;
import com.greenko.wind_turbine_monitoring.entity.TurbineMaster;
import com.greenko.wind_turbine_monitoring.repository.HourlyRepository;
import com.greenko.wind_turbine_monitoring.repository.TelementaryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.w3c.dom.stylesheets.LinkStyle;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class HourlyService {

    @Autowired
    private TelementaryRepository telemetryRepository;
    @Autowired
    private HourlyRepository hourlyDataRepository;

    /**
     * Aggregate 10-second telemetry into hourly data for a single turbine
     */
    public void aggregateHour(String turbineId, LocalDateTime hour) {

        LocalDateTime start = hour.withMinute(0).withSecond(0).withNano(0);
        LocalDateTime end = start.plusHours(1);

        List<TelementaryData> telemetryList =
                telemetryRepository.findByTurbineIdAndTimeStampBetween(turbineId, start, end);

        if (telemetryList.isEmpty()) return;

        // Compute averages
        double avgPower = telemetryList.stream()
                .mapToDouble(TelementaryData::getPower)
                .average()
                .orElse(0);

        double avgTemperature = telemetryList.stream()
                .mapToDouble(TelementaryData::getTemperature)
                .average()
                .orElse(0);

        // Simple anomaly rule: power < 100 or temperature > 50
        boolean anomaly = avgPower < 100 || avgTemperature > 50;

        HourlyData hourlyData = new HourlyData();
        hourlyData.setId(UUID.randomUUID().toString());
        hourlyData.setTurbineId(turbineId);
        hourlyData.setHour(start);
        hourlyData.setAvgPower(avgPower);
        hourlyData.setAvgTemperature(avgTemperature);
        hourlyData.setAnomaly(anomaly);

        hourlyDataRepository.save(hourlyData);
    }
}

