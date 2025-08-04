package com.tundo.app.Config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties(prefix = "deepseek.api")
@Getter
@Setter
public class DeepSeekConfig {
    private String key;
    private String url;
}