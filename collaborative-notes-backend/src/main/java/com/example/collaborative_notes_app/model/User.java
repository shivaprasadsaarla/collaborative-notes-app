package com.example.collaborative_notes_app.model;

import javax.persistence.*;
import java.util.HashSet;
import java.util.Set;
import com.example.collaborative_notes_app.model.Note;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@Entity
@Table(name = "users")
public class User {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String username;
    private String password;
    
    @ManyToMany(mappedBy = "collaborators")
    private Set<Note> notes = new HashSet<>();
    

    public User() {
    }

    public User(String username, String password) {
        this.username = username;
        this.password = password;
    }

    // --- getters / setters ---

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    // password is write-only in JSON
    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Set<Note> getNotes() {
        return notes;
    }

    public void setNotes(Set<Note> notes) {
        this.notes = notes;
    }

    public void addNote(Note note) {
        this.notes.add(note);
        note.getCollaborators().add(this);
    }

    public void removeNote(Note note) {
        this.notes.remove(note);
        note.getCollaborators().remove(this);
    }
}