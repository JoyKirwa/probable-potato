package com.tundo.app.Config;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.web.reactive.function.client.WebClient;
@Configuration
@RequiredArgsConstructor
public class WebClientConfig {
    private final OpenAIConfig openAIConfig;
    private final DeepSeekConfig deepSeekConfig;

    @Bean
    public WebClient openAIWebClient() {
        return WebClient.builder()
                .baseUrl(openAIConfig.getUrl())
                .defaultHeader(HttpHeaders.AUTHORIZATION, "Bearer " + openAIConfig.getApiKey())
                .defaultHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
                .build();
    }

    @Bean
    public WebClient deepSeekWebClient() {
        return WebClient.builder()
                .baseUrl(deepSeekConfig.getUrl())
                .defaultHeader(HttpHeaders.AUTHORIZATION, "Bearer " + deepSeekConfig.getKey())
                .defaultHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
                .build();
    }
}
