package com.example.collaborative_notes_app.dto;

import java.util.List;

public class UserWithNotesDTO {
    private Long id;
    private String username;
    private List<NoteDTO> notes;

    public UserWithNotesDTO() {}

    public UserWithNotesDTO(Long id, String username, List<NoteDTO> notes) {
        this.id = id;
        this.username = username;
        this.notes = notes;
    }

    public UserWithNotesDTO(com.example.collaborative_notes_app.model.User user) {
        this.id = user.getId();
        this.username = user.getUsername();
        this.notes = user.getNotes().stream()
            .map(NoteDTO::new)
            .collect(java.util.stream.Collectors.toList());
    }

    // Getters
    public Long getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public List<NoteDTO> getNotes() {
        return notes;
    }

    // Setters
    public void setId(Long id) {
        this.id = id;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setNotes(List<NoteDTO> notes) {
        this.notes = notes;
    }
}
