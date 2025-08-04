package com.tundo.app;

import com.tundo.app.Config.DeepSeekConfig;
import com.tundo.app.Config.OpenAIConfig;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;


@EnableConfigurationProperties({OpenAIConfig.class, DeepSeekConfig.class})
@SpringBootApplication
public class TundoAppApplication {

    public static void main(String[] args) {
        SpringApplication.run(TundoAppApplication.class, args);
    }

}
