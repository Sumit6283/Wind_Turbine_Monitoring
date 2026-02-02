package com.greenko.wind_turbine_monitoring.controller;

import com.greenko.wind_turbine_monitoring.dto.TurbineMasterDto;
import com.greenko.wind_turbine_monitoring.entity.HourlyData;
import com.greenko.wind_turbine_monitoring.entity.TurbineMaster;
import com.greenko.wind_turbine_monitoring.repository.HourlyRepository;
import com.greenko.wind_turbine_monitoring.service.TurbineService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/turbine")
public class TurbineController {

    TurbineService turbineService;

    public TurbineController(TurbineService turbineService) {
        this.turbineService = turbineService;
    }

    @PostMapping("/createTurbine")
    public ResponseEntity<TurbineMaster> saveMaster(@RequestBody TurbineMasterDto turbineMasterDto) {
        TurbineMaster turbineMaster = turbineService.saveTurbine(turbineMasterDto);
        return new ResponseEntity<>(turbineMaster, HttpStatus.OK);
    }

    @GetMapping("getTurbineByRegion")
    public ResponseEntity<List<TurbineMaster>> getTurbineByRegionFarm(@RequestParam(name = "region", required = true) String region, @RequestParam(name = "farm",required = false) String farm) {
        List<TurbineMaster> turbine = turbineService.getTurbineByRegionFarm(region, farm);
        return new ResponseEntity<>(turbine, HttpStatus.OK);
    }


    @GetMapping
    public ResponseEntity<List<TurbineMaster>> getTurbine() {
        List<TurbineMaster> turbine = turbineService.getAllTurbine();
        return new ResponseEntity<>(turbine, HttpStatus.OK);
    }

//    @GetMapping("/TelemetryData")
//    public ResponseEntity<TurbineMaster> getTelemetryData();
//}

    @GetMapping("/HourlyDataByRegion")
    public ResponseEntity<List<HourlyData>> getHourlyDataByRegion(@RequestParam(name = "region", required = true) String region, @RequestParam(name = "farm", required = true) String farm, @RequestParam(name = "date", required = false) String dateHour) {
        List<HourlyData> hourlyData = turbineService.getHourlyDataByRegion(region, farm, dateHour);
//        List<HourlyData> hourlyData = turbineService.getHourlyData(dateHour);
        return new ResponseEntity<>(hourlyData, HttpStatus.OK);
    }

    @GetMapping("/HourlyData")
    public ResponseEntity<List<HourlyData>> getHourlyData(@RequestParam(name = "date", required = true) String dateHour) {
        List<HourlyData> hourlyData = turbineService.getHourlyData(dateHour);
//        List<HourlyData> hourlyData = turbineService.getHourlyData(dateHour);
        return new ResponseEntity<>(hourlyData, HttpStatus.OK);
    }
}
