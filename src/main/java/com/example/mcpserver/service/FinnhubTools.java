package com.example.mcpserver.service;

import com.example.mcpserver.model.CompanyMetrics;
import com.example.mcpserver.model.FinnhubMetricsResponse;
import com.example.mcpserver.model.FinnhubQuoteResponse;
import com.example.mcpserver.model.StockQuote;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.time.Instant;

@Service
public class FinnhubTools {
    private final RestClient restClient;

    @Value("${finnhub.api.key}")
    private String apiKey;

    public FinnhubTools(RestClient.Builder builder) {
        this.restClient = builder
                .baseUrl("https://finnhub.io/api/v1")
                .build();
    }

    /**
     * MCP Tool: Fetch real-time stock quote for a listed company.
     * nexxar use-case: inject live share price into the investor
     * relations section of a digital annual report.
     */
    @Tool(description = """
        Fetch the current stock quote for a given ticker symbol.
        Returns price, change, % change, high, low and open.
        Use this to populate live financial data in annual reports.
        Example tickers: OMV.VI (OMV), STM (ST Micro), EVN.VI (EVN)
        """)
    public StockQuote getStockQuote(
            @ToolParam(description = "Stock ticker symbol, e.g. OMV.VI")
            String symbol) {

        var raw = restClient.get()
                .uri("/quote?symbol={s}&token={t}", symbol, apiKey)
                .retrieve()
                .body(FinnhubQuoteResponse.class);

        return new StockQuote(
                symbol,
                raw.c(),   // current price
                raw.d(),   // change
                raw.dp(),  // percent change
                raw.h(),   // high
                raw.l(),   // low
                raw.o(),   // open
                Instant.ofEpochSecond(raw.t())
        );
    }

    /**
     * MCP Tool: Fetch basic company financials (P/E, EPS, 52-week range).
     * nexxar use-case: auto-populate the "Key Figures" section.
     */
    @Tool(description = """
        Fetch key financial metrics for a company (P/E ratio, EPS,
        52-week high/low, market cap). Useful for populating the
        Key Performance Indicators section of annual reports.
        """)
    public CompanyMetrics getCompanyMetrics(
            @ToolParam(description = "Stock ticker symbol")
            String symbol) {

        var metrics = restClient.get()
                .uri("/stock/metric?symbol={s}&metric=all&token={t}",
                        symbol, apiKey)
                .retrieve()
                .body(FinnhubMetricsResponse.class);

        var m = metrics.metric();
        return new CompanyMetrics(
                symbol,
                m.get("peNormalizedAnnual"),
                m.get("epsNormalizedAnnual"),
                m.get("52WeekHigh"),
                m.get("52WeekLow"),
                m.get("marketCapitalization")
        );
    }
}
