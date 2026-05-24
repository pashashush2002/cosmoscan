package com.example.cosmoscan;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties("app.filestoringservice")
public record Properties(String resturl) {
}
