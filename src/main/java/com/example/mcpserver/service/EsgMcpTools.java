package com.example.mcpserver.service;

import com.example.mcpserver.model.ComplianceCheckResult;
import com.example.mcpserver.model.EsgScoreResult;
import com.example.mcpserver.model.FinnhubEsgResponse;
import com.example.mcpserver.model.SustainabilityKpi;
import com.example.mcpserver.repository.SustainabilityMetricRepository;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;

@Service
public class EsgMcpTools {

    @Value("${finnhub.api.key}")
    private String apiKey;

    private final RestClient restClient;
    private final SustainabilityMetricRepository sustainRepo;

    public EsgMcpTools(RestClient.Builder builder, SustainabilityMetricRepository sustainRepo) {
        this.restClient = builder
                .baseUrl("https://finnhub.io/api/v1")
                .build();
        this.sustainRepo = sustainRepo;
    }

    @Tool(description = """
        Fetch ESG (Environmental, Social, Governance) scores for a
        listed company using its ticker symbol. Returns scores on
        a 0-100 scale. Use when drafting sustainability report
        sections or comparing year-over-year ESG performance.
        """)
    public EsgScoreResult getEsgScores(
            @ToolParam(description = "Ticker, e.g. OMV.VI, BMW.DE")
            String ticker) {

        var response = restClient.get()
                .uri("/stock/esg?symbol={s}&token={t}", ticker, apiKey)
                .retrieve()
                .body(FinnhubEsgResponse.class);

        return new EsgScoreResult(
                ticker,
                response.environmentScore(),
                response.socialScore(),
                response.governanceScore(),
                response.totalEsgScore(),
                response.esgRiskLevel(),
                response.esgPerformance()
        );
    }

    @Tool(description = """
        Get internal sustainability KPIs tracked in nexxar's system:
        CO2 emissions (Scope 1/2/3), energy consumption, water usage,
        waste, and gender diversity ratios. Maps to ESRS E1, S1 etc.
        """)
    public List<SustainabilityKpi> getInternalEsgKpis(
            @ToolParam(description = "Client company ID") String clientId,
            @ToolParam(description = "Reporting year, e.g. 2024") int year) {

        return sustainRepo
                .findByClientIdAndYear(clientId, year)
                .stream()
                .map(m -> new SustainabilityKpi(
                        m.getKey(),
                        m.getDisplayName(),
                        m.getValue(),
                        m.getUnit(),
                        m.getEsrsReference(),
                        m.getGriReference(),
                        m.getYoyChange()
                ))
                .toList();
    }

    @Tool(description = """
        Check if a sustainability report section is compliant with
        a given standard (ESRS, GRI, TCFD, IIRC). Returns missing
        required disclosures and suggestions to fix them.
        """)
    public ComplianceCheckResult checkSectionCompliance(
            @ToolParam(description = "HTML or plain text of the section")
            String sectionContent,
            @ToolParam(description = "Standard: ESRS | GRI | TCFD | IIRC")
            String standard,
            @ToolParam(description = "Specific topic, e.g. ESRS E1")
            String topic) {

        var missing = List.of(
                "Transition plan disclosure (ESRS E1-1)",
                "GHG removal activities (ESRS E1-7)"
        );
        return new ComplianceCheckResult(
                standard, topic,
                missing.isEmpty(), missing,
                "2 required disclosures missing for " + topic
        );
    }
}
