package com.example.mcpserver.repository;

import com.example.mcpserver.model.SustainabilityMetric;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class SustainabilityMetricRepository {

    private static final List<SustainabilityMetric> MOCK_METRICS = List.of(
            new SustainabilityMetric("co2_scope1_kt", "CO2 Scope 1 Emissions",
                    142.3, "kt CO2e", "ESRS E1-6", "GRI 305-1", -3.2),
            new SustainabilityMetric("co2_scope2_kt", "CO2 Scope 2 Emissions",
                    87.1, "kt CO2e", "ESRS E1-6", "GRI 305-2", -8.5),
            new SustainabilityMetric("co2_scope3_kt", "CO2 Scope 3 Emissions",
                    1205.6, "kt CO2e", "ESRS E1-6", "GRI 305-3", -1.4),
            new SustainabilityMetric("energy_gwh", "Total Energy Consumption",
                    3420.0, "GWh", "ESRS E1-5", "GRI 302-1", 2.1),
            new SustainabilityMetric("water_million_m3", "Water Consumption",
                    4.7, "million m³", "ESRS E3-4", "GRI 303-5", -5.0),
            new SustainabilityMetric("waste_kt", "Total Waste Generated",
                    38.9, "kt", "ESRS E5-4", "GRI 306-3", -2.8),
            new SustainabilityMetric("gender_leadership_pct", "Female Leadership Ratio",
                    34.0, "%", "ESRS S1-9", "GRI 405-1", 2.5)
    );

    public List<SustainabilityMetric> findByClientIdAndYear(String clientId, int year) {
        return MOCK_METRICS;
    }
}
