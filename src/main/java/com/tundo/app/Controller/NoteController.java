package com.tundo.app.Controller;


import com.tundo.app.DTO.NoteDTO;
import com.tundo.app.Service.NoteService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/notes")
@RequiredArgsConstructor
public class NoteController {

    private final NoteService noteService;

    @GetMapping("/{userId}")
    public ResponseEntity<List<NoteDTO>> getNotes(@PathVariable String userId) {
        return ResponseEntity.ok(noteService.getNotesByUserId(userId));
    }
}


