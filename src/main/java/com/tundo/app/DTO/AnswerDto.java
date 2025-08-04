package com.tundo.app.DTO;
import lombok.*;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AnswerDto {
    private String model;
    private String answer;
}
