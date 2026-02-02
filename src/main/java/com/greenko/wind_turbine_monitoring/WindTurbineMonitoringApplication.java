package com.greenko.wind_turbine_monitoring;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling


public class WindTurbineMonitoringApplication {

	public static void main(String[] args) {
		SpringApplication.run(WindTurbineMonitoringApplication.class, args);
	}

}
