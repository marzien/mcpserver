package com.example.mcpserver.repository;

import com.example.mcpserver.model.KpiValue;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class KpiValueRepository {

    private final Map<String, KpiValue> store = new ConcurrentHashMap<>(Map.of(
            "revenue_eur_m",
            new KpiValue("revenue_eur_m", 18420.0, "Annual Report 2024",
                    Instant.parse("2024-09-01T00:00:00Z")),
            "headcount",
            new KpiValue("headcount", 42300.0, "HR System Export",
                    Instant.parse("2024-10-01T00:00:00Z")),
            "co2_emissions_kt",
            new KpiValue("co2_emissions_kt", 229.4, "ESG Data Platform",
                    Instant.parse("2024-10-15T00:00:00Z")),
            "energy_gwh",
            new KpiValue("energy_gwh", 3420.0, "Energy Management System",
                    Instant.parse("2024-10-15T00:00:00Z")),
            "ebit_eur_m",
            new KpiValue("ebit_eur_m", 2150.0, "Finance Report Q3",
                    Instant.parse("2024-11-01T00:00:00Z"))
    ));

    public Optional<KpiValue> findByKey(String key) {
        return Optional.ofNullable(store.get(key));
    }

    public void save(KpiValue kpi) {
        store.put(kpi.getKey(), kpi);
    }
}
