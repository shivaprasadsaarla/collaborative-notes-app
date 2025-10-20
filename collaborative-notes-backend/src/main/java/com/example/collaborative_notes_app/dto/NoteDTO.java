package com.example.collaborative_notes_app.dto;


import java.time.LocalDateTime;
import java.util.Set;
import java.util.stream.Collectors;
import com.example.collaborative_notes_app.model.*;
import com.example.collaborative_notes_app.model.Note;
import com.example.collaborative_notes_app.model.User;

public class NoteDTO {
    private Long id;
    private String title;
    private String content;
    private String category;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private boolean pinned;
    private Set<UserDTO> collaborators;

    public NoteDTO() {}

    public NoteDTO(Note note) {
        this.id = note.getId();
        this.title = note.getTitle();
        this.content = note.getContent();
        this.category = note.getCategory();
        this.createdAt = note.getCreatedAt();
        this.updatedAt = note.getUpdatedAt();
        this.pinned = note.isPinned();

        // Convert User entities to UserDTOs
        if (note.getCollaborators() != null) {
            this.collaborators = note.getCollaborators().stream()
                .map(UserDTO::new)
                .collect(Collectors.toSet());
        }
    }

    // Getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }

    public boolean isPinned() { return pinned; }
    public void setPinned(boolean pinned) { this.pinned = pinned; }

    public Set<UserDTO> getCollaborators() { return collaborators; }
    public void setCollaborators(Set<UserDTO> collaborators) { this.collaborators = collaborators; }
}
