package com.tundo.app.models;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;


@Getter
@Setter
@NoArgsConstructor
@Entity
@Builder
@AllArgsConstructor

public class ChatQuery {
@Id

        private String queryId;
        private String userId;       // User who sent the query
        private String message;
        @OneToMany(mappedBy = "chatQuery", cascade = CascadeType.ALL, orphanRemoval = true)
        private List <ChatResponse> responses; // Responses from different models
        private LocalDateTime createdAt; // Timestamp



}
