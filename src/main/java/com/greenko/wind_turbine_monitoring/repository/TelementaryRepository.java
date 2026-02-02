package com.greenko.wind_turbine_monitoring.repository;

import com.greenko.wind_turbine_monitoring.entity.HourlyData;
import com.greenko.wind_turbine_monitoring.entity.TelementaryData;
import com.greenko.wind_turbine_monitoring.entity.TurbineMaster;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface TelementaryRepository extends JpaRepository<TelementaryData, String> {
    List<TelementaryData> findByTurbineIdAndTimeStampBetween(
            String turbineId,
            LocalDateTime start,
            LocalDateTime end
    );

    // Optional: Find latest hourly aggregate for a turbine
//    List<HourlyData> findTop1ByTurbineOrderByHourTimestampDesc(TurbineMaster turbine);
}
