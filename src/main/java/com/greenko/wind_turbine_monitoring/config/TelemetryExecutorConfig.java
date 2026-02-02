package com.greenko.wind_turbine_monitoring.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Configuration
public class TelemetryExecutorConfig {
    @Bean(name = "telemetryExecutor")
    public ExecutorService telemetryExecutor() {
        return Executors.newFixedThreadPool(16); // tune for CPU
    }
}
