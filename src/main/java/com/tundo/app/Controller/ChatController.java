package com.tundo.app.Controller;


import com.tundo.app.DTO.QueryRequestDto;
import com.tundo.app.DTO.QueryResponseDto;
import com.tundo.app.Service.ChatService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/chat")
@RequiredArgsConstructor
public class ChatController {

    private final ChatService chatService;

    @PostMapping("/query")
    public ResponseEntity<QueryResponseDto> handleQuery(@RequestBody QueryRequestDto request) {
        return ResponseEntity.ok(chatService.handleUserQuery(request));
    }

    @PostMapping("/choose")
    public ResponseEntity<?> chooseAnswer(
            @RequestParam String userId,
            @RequestParam String queryId,
            @RequestParam String selectedModel) {
        chatService.saveSelectedAnswer(userId, queryId, selectedModel);
        return ResponseEntity.ok().body("{\"status\": \"success\"}");
    }
}


