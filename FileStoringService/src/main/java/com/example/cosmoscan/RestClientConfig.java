package com.example.cosmoscan;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@RequiredArgsConstructor
@Configuration
@EnableConfigurationProperties(Properties.class)
public class RestClientConfig {
    private final Properties properties;

    @Bean
    public RestClient analysisClient() {
        return RestClient.builder()
                .baseUrl(properties.resturl())
                .build();
    }
}
