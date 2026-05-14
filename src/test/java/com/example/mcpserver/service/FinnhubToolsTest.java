package com.example.mcpserver.service;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Primary;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.mock.http.client.MockClientHttpResponse;
import org.springframework.web.client.RestClient;

import java.nio.charset.StandardCharsets;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

@SpringBootTest
class FinnhubToolsTest {

    @TestConfiguration
    static class MockRestClientConfig {

        @Bean
        @Primary
        RestClient.Builder testRestClientBuilder() {
            return RestClient.builder()
                    .requestInterceptor((request, body, execution) -> {
                        String uri = request.getURI().toString();

                        if (uri.contains("/quote")) {
                            var response = new MockClientHttpResponse(
                                    """
                                    {"c":182.5,"d":1.2,"dp":0.66,"h":184.0,"l":181.0,"o":181.5,"t":1715000000}
                                    """.getBytes(StandardCharsets.UTF_8),
                                    HttpStatus.OK);
                            response.getHeaders().setContentType(MediaType.APPLICATION_JSON);
                            return response;
                        }

                        if (uri.contains("/metric")) {
                            var response = new MockClientHttpResponse(
                                    """
                                    {"metric":{"peNormalizedAnnual":28.5,"epsNormalizedAnnual":6.13,\
                                    "52WeekHigh":199.0,"52WeekLow":150.0,"marketCapitalization":2800000.0}}
                                    """.getBytes(StandardCharsets.UTF_8),
                                    HttpStatus.OK);
                            response.getHeaders().setContentType(MediaType.APPLICATION_JSON);
                            return response;
                        }

                        return execution.execute(request, body);
                    });
        }
    }

    @Autowired
    private FinnhubTools tools;

    @Test
    void shouldReturnStockQuote() {
        var quote = tools.getStockQuote("AAPL");
        assertThat(quote.symbol()).isEqualTo("AAPL");
        assertThat(quote.current()).isEqualTo(182.5);
    }

    @Test
    void shouldReturnCompanyMetrics() {
        var metrics = tools.getCompanyMetrics("AAPL");
        assertThat(metrics).isNotNull();
        assertThat(metrics.symbol()).isEqualTo("AAPL");
    }
}
