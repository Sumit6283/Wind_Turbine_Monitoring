package com.greenko.wind_turbine_monitoring.scheduler;


import com.greenko.wind_turbine_monitoring.entity.TelementaryData;
import com.greenko.wind_turbine_monitoring.repository.HourlyRepository;
import com.greenko.wind_turbine_monitoring.repository.TelementaryRepository;
import com.greenko.wind_turbine_monitoring.repository.TurbineMasterRepository;
import com.greenko.wind_turbine_monitoring.service.HourlyService;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Component
@RequiredArgsConstructor
public class HourlySimulator {
    private final HourlyService aggregationService;
    private final TurbineMasterRepository turbineMasterRepository;

    /**
     * Run every hour at 5th minute
     */
    @Scheduled(cron = "0 08 * * * *")
    public void runHourlyAggregation() {
        LocalDateTime previousHour = LocalDateTime.now().minusHours(0);

        turbineMasterRepository.findAll().forEach(turbine -> {
            aggregationService.aggregateHour(turbine.getTurbineId(), previousHour);
        });
    }
}

