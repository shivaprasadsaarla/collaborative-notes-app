package com.example.collaborative_notes_app.dto;
import java.util.Set;

public class NoteRequest {
    private String title;
    private String content;
    private String category;
    private boolean pinned;
    private Set<Long> collaboratorIds;

    public NoteRequest() {}

    // getters / setters
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public boolean isPinned() { return pinned; }
    public void setPinned(boolean pinned) { this.pinned = pinned; }

    public Set<Long> getCollaboratorIds() { return collaboratorIds; }
    public void setCollaboratorIds(Set<Long> collaboratorIds) { this.collaboratorIds = collaboratorIds; }
}