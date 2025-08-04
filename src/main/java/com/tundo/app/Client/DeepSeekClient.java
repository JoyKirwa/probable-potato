package com.tundo.app.Client;

import com.tundo.app.DTO.AnswerDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;
import org.springframework.stereotype.Service;


import java.util.List;
import java.util.Map;

@Component
@Service
@RequiredArgsConstructor

    public class DeepSeekClient {

        private final WebClient deepSeekWebClient;

        public Mono<AnswerDto> getResponse(String prompt) {
            Map<String, Object> requestBody = Map.of(
                    "model", "deepseek-chat", // Use correct model if different
                    "messages", List.of(
                            Map.of("role", "user", "content", prompt)
                    ),
                    "temperature", 0.7
            );

            return deepSeekWebClient.post()
                    .uri("/chat/completions")
                    .bodyValue(requestBody)
                    .retrieve()
                    .bodyToMono(Map.class)
                    .map(response -> {
                        List<Map<String, Object>> choices = (List<Map<String, Object>>) response.get("choices");
                        Map<String, Object> message = (Map<String, Object>) choices.get(0).get("message");
                        String content = (String) message.get("content");

                        return AnswerDto.builder()
                                .model("deepseek")
                                .answer(content)
                                .build();
                    });
        }
    }



