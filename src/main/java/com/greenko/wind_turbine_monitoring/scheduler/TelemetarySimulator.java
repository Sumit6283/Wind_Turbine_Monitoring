package com.greenko.wind_turbine_monitoring.scheduler;

import com.greenko.wind_turbine_monitoring.entity.TelementaryData;
import com.greenko.wind_turbine_monitoring.repository.TelementaryRepository;
import com.greenko.wind_turbine_monitoring.repository.TurbineMasterRepository;
import com.greenko.wind_turbine_monitoring.service.TurbineService;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.ExecutorService;

@Component
@RequiredArgsConstructor
public class TelemetarySimulator {
    private final TurbineService telemetryService;
    private final TelementaryRepository turbineRepository;
    private final TurbineMasterRepository turbineMasterRepository;
    private final Random random = new Random();
    private final ExecutorService telemetryExecutor;

    // Every 10 seconds
    @Scheduled(fixedRate = 10000)
    public void generateTelemetry() {

        turbineMasterRepository.findAll().forEach(turbine -> {
            telemetryExecutor.submit(() -> {

            TelementaryData telementaryData = new TelementaryData();
            telementaryData.setId(UUID.randomUUID().toString());
            telementaryData.setTurbineId(turbine.getTurbineId());
            telementaryData.setTimeStamp(LocalDateTime.now());
            telementaryData.setWindSpeed(3 + random.nextDouble() * 10);
            telementaryData.setPower(200 + random.nextDouble() * 500);
            telementaryData.setTemperature(30 + random.nextDouble() * 10);

            telemetryService.saveTelementaryData(telementaryData);
            });
        });
    }
}
