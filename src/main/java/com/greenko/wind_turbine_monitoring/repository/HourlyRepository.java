package com.greenko.wind_turbine_monitoring.repository;

import com.greenko.wind_turbine_monitoring.entity.HourlyData;
import com.greenko.wind_turbine_monitoring.entity.TurbineMaster;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface HourlyRepository extends JpaRepository<HourlyData, String> {

//    List<HourlyData> findAllByRegionAndFarmAndHourBetween(String region,String farm, LocalDateTime dateHour, LocalDateTime endDate);

    List<HourlyData> findByTurbineMaster_RegionAndTurbineMaster_FarmAndHourBetween(
            String region, String farm, LocalDateTime start, LocalDateTime end
    );

//    List<HourlyData> findByDateBetween(String dateHour);
    List<HourlyData> findAllByHourBetween(LocalDateTime dateHour, LocalDateTime endDate);

}
