    package com.tundo.app.models;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "notes")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor

@Getter

public class Note {

    @Id
    private String noteId;

    private String userId;

    private String query;

    private String answer;

    private String model;

    private LocalDateTime createdAt;
}


