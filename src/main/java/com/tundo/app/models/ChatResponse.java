package com.tundo.app.models;

import lombok.*;

import jakarta.persistence.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
public class ChatResponse {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String model;

    @Lob
    private String answer;

    @ManyToOne
    @JoinColumn(name = "query_id")
    private ChatQuery chatQuery;
}
