package com.example.collaborative_notes_app.controller;


import com.example.collaborative_notes_app.dto.NoteDTO;
import com.example.collaborative_notes_app.dto.NoteRequest;
import com.example.collaborative_notes_app.service.NoteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notes")
public class NoteController {

    @Autowired
    private NoteService noteService;

    @GetMapping
    public List<NoteDTO> all() {
        return noteService.getAllNotes();
    }

    @GetMapping("/{id}")
    public NoteDTO get(@PathVariable Long id) {
        return noteService.getNoteById(id);
    }

    @PostMapping
    public ResponseEntity<NoteDTO> create(@RequestBody NoteRequest req) {
        return ResponseEntity.ok(noteService.createNote(req));
    }

    @PutMapping("/{id}")
    public NoteDTO update(@PathVariable Long id, @RequestBody NoteRequest req) {
        return noteService.updateNote(id, req);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        noteService.deleteNote(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{noteId}/collaborators/{userId}")
    public NoteDTO addCollaborator(@PathVariable Long noteId, @PathVariable Long userId) {
        return noteService.addCollaborator(noteId, userId);
    }

    @DeleteMapping("/{noteId}/collaborators/{userId}")
    public NoteDTO removeCollaborator(@PathVariable Long noteId, @PathVariable Long userId) {
        return noteService.removeCollaborator(noteId, userId);
    }
}