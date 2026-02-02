package com.greenko.wind_turbine_monitoring.service;
import com.greenko.wind_turbine_monitoring.dto.TurbineMasterDto;
import com.greenko.wind_turbine_monitoring.entity.HourlyData;
import com.greenko.wind_turbine_monitoring.entity.TelementaryData;
import com.greenko.wind_turbine_monitoring.entity.TurbineMaster;
import com.greenko.wind_turbine_monitoring.repository.HourlyRepository;
import com.greenko.wind_turbine_monitoring.repository.TelementaryRepository;
import com.greenko.wind_turbine_monitoring.repository.TurbineMasterRepository;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.UUID;


@Service
public class TurbineService {

    TurbineMasterRepository turbineMasterRepository;
    TelementaryRepository telementaryRepository;
    HourlyRepository hourlyRepository;

    public TurbineService(TurbineMasterRepository turbineMasterRepository, TelementaryRepository telementaryRepository, HourlyRepository hourlyRepository) {
        this.turbineMasterRepository = turbineMasterRepository;
        this.telementaryRepository = telementaryRepository;
        this.hourlyRepository = hourlyRepository;
    }

    public TurbineMaster saveTurbine(TurbineMasterDto turbineMasterDto){
        TurbineMaster turbineMaster = new TurbineMaster();
        turbineMaster.setTurbineId(UUID.randomUUID().toString());
        turbineMaster.setRegion(turbineMasterDto.region());
        turbineMaster.setFarm(turbineMasterDto.farm());
        turbineMaster.setCapacity(turbineMasterDto.capacity());
        return turbineMasterRepository.save(turbineMaster);
    }

    public TelementaryData saveTelementaryData(TelementaryData data){
        return telementaryRepository.save(data);

    }

    public List<TurbineMaster> getAllTurbine(){
        return turbineMasterRepository.findAll();
    }

    public List<TurbineMaster> getTurbineByRegionFarm(String region, String farm){
        return turbineMasterRepository.findByRegionAndFarm(region,farm);
    }

    public List<HourlyData> getHourlyDataByRegion(String region, String farm, String dateHour){
        String input = "2026-02-01 20:29:21.957050";
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSSSSS");
        dateHour = dateHour+" 00:00:00.000000";
        String dateHourEnd = dateHour+" 00:00:00.000000";
        LocalDateTime dateTime = LocalDateTime.parse(input, formatter);
        LocalDateTime endDate = LocalDateTime.parse(dateHour, formatter);
        endDate = endDate.plusDays(1);
        return hourlyRepository.findByTurbineMaster_RegionAndTurbineMaster_FarmAndHourBetween(region,farm,dateTime, endDate);
//        return hourlyRepository.findAllByRegionAndFarmAndHourBetween(region,farm,dateTime, endDate);

    }
    public List<HourlyData> getHourlyData(String dateHour){
        String input = "2026-02-01 20:29:21.957050";
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSSSSS");
        dateHour = dateHour+" 00:00:00.000000";
        String dateHourEnd = dateHour+" 00:00:00.000000";
        LocalDateTime dateTime = LocalDateTime.parse(dateHour, formatter);
        LocalDateTime endDate = LocalDateTime.parse(dateHour, formatter);
        endDate = endDate.plusDays(1);
        //        return hourlyRepository.findByRegionAndFarmAndDate(region,farm,dateHour);
        return hourlyRepository.findAllByHourBetween(dateTime,endDate);

    }
}
