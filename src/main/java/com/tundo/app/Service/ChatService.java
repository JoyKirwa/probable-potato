package com.tundo.app.Service;


import com.tundo.app.DTO.QueryRequestDto;
import com.tundo.app.DTO.QueryResponseDto;

public interface ChatService {
    QueryResponseDto handleUserQuery(QueryRequestDto requestDto);
    void saveSelectedAnswer(String userId, String queryId, String selectedModel);
}


