package com.tundo.app.Client;

import com.tundo.app.DTO.AnswerDto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Component
@Service
@AllArgsConstructor
@Builder
    public class OpenAIClient {
    private final WebClient openAIWebClient;


    public Mono<AnswerDto> getResponse(String prompt) {
        Map<String, Object> body = Map.of(
                "model", "gpt-3.5-turbo",
                "messages", List.of(Map.of("role", "user", "content", prompt)),
                "temperature", 0.7
        );

        return openAIWebClient.post()
                .uri("/chat/completions")
                .bodyValue(body)
                .retrieve()
                .bodyToMono(Map.class)
                .map(response -> {
                    List<Map<String, Object>> choices = (List<Map<String, Object>>) response.get("choices");
                    Map<String, Object> message = (Map<String, Object>) choices.get(0).get("message");
                    String content = (String) message.get("content");
                    System.out.println("THIS IS THE RESPONSE: " + content);
                    return AnswerDto.builder()
                            .model("openai")
                            .answer(content)
                            .build();
                });
    }
}




