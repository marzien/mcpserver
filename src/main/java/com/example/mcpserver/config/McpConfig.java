package com.example.mcpserver.config;

import com.example.mcpserver.service.EsgMcpTools;
import com.example.mcpserver.service.FinnhubTools;
import com.example.mcpserver.service.NxrEditMcpTools;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class McpConfig {

    @Bean
    public RestClient.Builder restClientBuilder() {
        return RestClient.builder();
    }

    @Bean
    public ToolCallbackProvider mcpTools(FinnhubTools finnhubMcpTools,
                                         EsgMcpTools esgMcpTools,
                                         NxrEditMcpTools nxrEditMcpTools) {
        return MethodToolCallbackProvider.builder()
                .toolObjects(finnhubMcpTools, esgMcpTools, nxrEditMcpTools)
                .build();
    }
}
