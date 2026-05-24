package com.example.cosmoscan;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties("app.apigateway")
public record Properties(String filestoringserviceurl, String fileanalysisserviceurl) {
}
