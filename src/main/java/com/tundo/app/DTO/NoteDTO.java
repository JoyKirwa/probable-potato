package com.tundo.app.DTO;

import lombok.*;


import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data



public class NoteDTO {
    private String noteId;
    private String query;
    private String answer;
    private String model;
    private LocalDateTime createdAt;
}
