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
    public RestClient storingRestClient() {
        return RestClient.builder()
                .baseUrl(properties.filestoringserviceurl())
                .build();
    }

    @Bean
    public RestClient analysisRestClient() {
        return RestClient.builder()
                .baseUrl(properties.fileanalysisserviceurl())
                .build();
    }
}
