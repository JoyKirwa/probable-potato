package com.tundo.app.Service;


import com.tundo.app.Client.DeepSeekClient;
import com.tundo.app.Client.OpenAIClient;
import com.tundo.app.DTO.AnswerDto;
import com.tundo.app.DTO.QueryRequestDto;
import com.tundo.app.DTO.QueryResponseDto;
import com.tundo.app.Repository.ChatQueryRepository;
import com.tundo.app.Repository.ChatResponseRepository;
import com.tundo.app.Repository.NoteRepository;
import com.tundo.app.models.ChatQuery;
import com.tundo.app.models.ChatResponse;
import com.tundo.app.models.Note;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ChatServiceImpl implements ChatService {

    private final ChatQueryRepository chatQueryRepo;
    private final ChatResponseRepository chatResponseRepo;
    private final NoteRepository noteRepo;
    private final OpenAIClient openAIClient;
    private final DeepSeekClient deepSeekClient;
    private final ContextService contextService;



    // 1. Handle AI chat query and save results
    @Override
    public QueryResponseDto handleUserQuery(QueryRequestDto requestDto) {
        // Create query entity
        ChatQuery query = new ChatQuery();
        query.setQueryId(UUID.randomUUID().toString());
        query.setUserId(requestDto.getUserId());
        query.setMessage(requestDto.getMessage());

        // Build response entities with real API call results
        List<ChatResponse> responses = List.of("openai").stream()
                .map(model -> {
                    ChatResponse response = new ChatResponse();
                    response.setModel(model);
                    response.setAnswer(
                            String.valueOf(model.equals("openai")
                                    ?openAIClient.getResponse(buildContextAwareMessage(requestDto)).block()
                                    : deepSeekClient.getResponse(requestDto.getMessage()).block())
                    );
                    response.setChatQuery(query);
                    return response;
                }).toList();

        query.setResponses(responses);
        chatQueryRepo.save(query);

        // Build DTO response
        List<AnswerDto> dtoResponses = responses.stream().map(resp -> {
            AnswerDto dto = new AnswerDto();
            dto.setModel(resp.getModel());
            dto.setAnswer(resp.getAnswer());
            return dto;
        }).toList();

        QueryResponseDto responseDto = new QueryResponseDto();
        responseDto.setQueryId(query.getQueryId());
        responseDto.setResponse(dtoResponses);

        return responseDto;
    }


    // 2. Save selected model's answer as a note
    @Override
    public void saveSelectedAnswer(String userId, String queryId, String selectedModel) {
        ChatQuery query = chatQueryRepo.findById(queryId)
                .orElseThrow(() -> new RuntimeException("Query not found"));

        ChatResponse selectedResponse = query.getResponses().stream()
                .filter(r -> r.getModel().equalsIgnoreCase(selectedModel))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Response for model not found"));

        Note note = new Note();
        note.setNoteId(UUID.randomUUID().toString());
        note.setUserId(userId);
        note.setQuery(query.getMessage());
        note.setAnswer(selectedResponse.getAnswer());
        note.setModel(selectedModel);
        note.setCreatedAt(LocalDateTime.now());

        noteRepo.save(note);
    }
    private String buildContextAwareMessage(QueryRequestDto dto) {
        String context = contextService.getKCBContext();

        StringBuilder prompt = new StringBuilder();
        prompt.append("You are a financial advisor at KCB Bank. ");
        prompt.append("Use the following context about KCB’s offerings and the user's financial details to give tailored investment or saving advice.\n\n");

        prompt.append("User Profile:\n");
        prompt.append("Age: ").append(dto.getAge()).append("\n");
        prompt.append("Goal: ").append(dto.getGoal()).append("\n");
        prompt.append("Investment Amount: KES ").append(dto.getInvestmentAmount()).append(" per month\n\n");

        prompt.append("KCB Products:\n").append(context).append("\n");

        if (dto.getFreeTextQuery() != null && !dto.getFreeTextQuery().isBlank()) {
            prompt.append("User's question: ").append(dto.getFreeTextQuery()).append("\n");
        }

        return prompt.toString();
    }

}



