package com.tundo.app.Service;

import com.tundo.app.DTO.NoteDTO;

import java.util.List;

public interface NoteService {
    List<NoteDTO> getNotesByUserId(String userId);
}

