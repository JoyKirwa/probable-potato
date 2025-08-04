package com.tundo.app.Service;


import com.tundo.app.DTO.NoteDTO;
import com.tundo.app.Repository.NoteRepository;
import lombok.RequiredArgsConstructor;
import com.tundo.app.models.Note;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class NoteServiceImpl implements NoteService {

    private final NoteRepository noteRepository;

    @Override
    public List<NoteDTO> getNotesByUserId(String userId) {
        List<Note> notes = noteRepository.findByUserId(userId);

        return notes.stream().map(note -> NoteDTO.builder()
                        .noteId(note.getNoteId())
                        .query(note.getQuery())
                        .answer(note.getAnswer())
                        .model(note.getModel())
                        .createdAt(note.getCreatedAt())
                        .build())
                .collect(Collectors.toList());
    }
}


