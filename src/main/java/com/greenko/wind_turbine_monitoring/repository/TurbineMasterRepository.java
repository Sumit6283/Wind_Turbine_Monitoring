package com.greenko.wind_turbine_monitoring.repository;

import com.greenko.wind_turbine_monitoring.entity.TelementaryData;
import com.greenko.wind_turbine_monitoring.entity.TurbineMaster;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface TurbineMasterRepository extends JpaRepository<TurbineMaster, String> {
    List<TurbineMaster> findByRegionAndFarm(String region,String farm);

}
