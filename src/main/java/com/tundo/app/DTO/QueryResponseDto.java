package com.tundo.app.DTO;

import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@Builder
@AllArgsConstructor
public class QueryResponseDto {
    private String queryId;
    private List<AnswerDto> response;

}
