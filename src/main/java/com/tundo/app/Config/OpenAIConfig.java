package com.tundo.app.Config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties(prefix = "spring.ai.api")
@Getter
@Setter
public class OpenAIConfig {
    private String apiKey;
    private String url;
}