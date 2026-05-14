package com.example.mcpserver;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnWebApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.web.authentication.preauth.PreAuthenticatedAuthenticationToken;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

@Configuration
@EnableWebSecurity
@ConditionalOnWebApplication(type = ConditionalOnWebApplication.Type.SERVLET)
public class McpSecurityConfig {

    @Value("${mcp.server.api-key}")
    private String expectedApiKey;

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http)
            throws Exception {

        http
                // Add API-key check before every request to /mcp
                .addFilterBefore(apiKeyFilter(),
                        UsernamePasswordAuthenticationFilter.class)
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/mcp/**").authenticated()
                        .anyRequest().permitAll()
                )
                // MCP uses its own session via Streamable HTTP
                .sessionManagement(s -> s
                        .sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .csrf(csrf -> csrf.disable());

        return http.build();
    }

    @Bean
    public OncePerRequestFilter apiKeyFilter() {
        return new OncePerRequestFilter() {
            @Override
            protected void doFilterInternal(HttpServletRequest req,
                                            HttpServletResponse res, FilterChain chain)
                    throws ServletException, IOException {

                String key = req.getHeader("X-API-Key");

                if (!req.getRequestURI().startsWith("/mcp")) {
                    chain.doFilter(req, res); // skip non-MCP routes
                    return;
                }

                if (expectedApiKey.equals(key)) {
                    // Mark request as authenticated
                    var auth = new PreAuthenticatedAuthenticationToken(
                            "mcp-client", key,
                            List.of(new SimpleGrantedAuthority("ROLE_MCP")));
                    SecurityContextHolder.getContext()
                            .setAuthentication(auth);
                    chain.doFilter(req, res);
                } else {
                    res.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                    res.getWriter().write("Invalid or missing X-API-Key");
                }
            }
        };
    }

    // For production: replace API key with OAuth2 JWT:
    // http.oauth2ResourceServer(oauth2 -> oauth2.jwt(Customizer.withDefaults()));
    // + set: spring.security.oauth2.resourceserver.jwt.issuer-uri=...
}
