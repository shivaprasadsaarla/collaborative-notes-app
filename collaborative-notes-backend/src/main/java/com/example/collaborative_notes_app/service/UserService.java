package com.example.collaborative_notes_app.service;

import com.example.collaborative_notes_app.dto.NoteDTO;
import com.example.collaborative_notes_app.dto.UserDTO;
import com.example.collaborative_notes_app.dto.UserWithNotesDTO;
import com.example.collaborative_notes_app.model.Note;
import com.example.collaborative_notes_app.model.User;
import com.example.collaborative_notes_app.repository.UserRepository;

import com.example.collaborative_notes_app.repository.NoteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private NoteRepository noteRepository;

    private UserDTO toDTO(User u) {
        return new UserDTO(u.getId(), u.getUsername());
    }

    public List<UserDTO> getAllUsers() {
        return userRepository.findAll().stream().map(this::toDTO).collect(Collectors.toList());
    }

    public UserDTO getUserById(Long id) {
        User u = userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found"));
        return toDTO(u);
    }

    public UserDTO createUser(User user) {
        User saved = userRepository.save(user);
        return toDTO(saved);
    }

    public UserWithNotesDTO getUserWithNotes(Long userId) {
    // First check if user exists
    User user = userRepository.findById(userId)
        .orElseThrow(() -> new NoSuchElementException("User not found with ID: " + userId));

    // Get all notes for the user (can be empty list)
    List<Note> notes = noteRepository.findAllNotesByUserId(userId);

    // Convert notes to DTOs
    List<NoteDTO> noteDTOs = notes.stream()
        .map(NoteDTO::new)
        .collect(Collectors.toList());

    return new UserWithNotesDTO(user.getId(), user.getUsername(), noteDTOs);
}
@Transactional
public void deleteAllNotesByUserId(Long userId) {
    User user = userRepository.findById(userId)
        .orElseThrow(() -> new RuntimeException("User not found"));
    noteRepository.deleteNoteCollaborationsByUserId(user);
}






}