package com.example.collaborative_notes_app.service;


import com.example.collaborative_notes_app.dto.NoteDTO;
import com.example.collaborative_notes_app.dto.NoteRequest;
import com.example.collaborative_notes_app.dto.UserDTO;
import com.example.collaborative_notes_app.model.Category;
import com.example.collaborative_notes_app.model.Note;
import com.example.collaborative_notes_app.model.User;
import com.example.collaborative_notes_app.repository.CategoryRepository;
import com.example.collaborative_notes_app.repository.NoteRepository;
import com.example.collaborative_notes_app.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class NoteService {

    @Autowired
    private NoteRepository noteRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    private NoteDTO toDTO(Note n) {
        NoteDTO dto = new NoteDTO();
        dto.setId(n.getId());
        dto.setTitle(n.getTitle());
        dto.setContent(n.getContent());
        dto.setCategory(n.getCategory() != null ? n.getCategory() : null);


        dto.setCreatedAt(n.getCreatedAt());
        dto.setUpdatedAt(n.getUpdatedAt());
        dto.setPinned(n.isPinned());
        Set<UserDTO> collab = n.getCollaborators().stream()
                .map(u -> new UserDTO(u.getId(), u.getUsername()))
                .collect(Collectors.toSet());
        dto.setCollaborators(collab);
        return dto;
    }

    public List<NoteDTO> getAllNotes() {
        return noteRepository.findAll().stream().map(this::toDTO).collect(Collectors.toList());
    }

    public NoteDTO getNoteById(Long id) {
        Note n = noteRepository.findById(id).orElseThrow(() -> new NoSuchElementException("Note not found"));
        return toDTO(n);
    }

    @Transactional
    public NoteDTO createNote(NoteRequest req) {
        Note n = new Note();
        n.setTitle(req.getTitle());
        n.setContent(req.getContent());
        // handle category by name or id (req.getCategory expected to be name)
        if (req.getCategory() != null) {
            Category cat = categoryRepository.findByName(req.getCategory())
                    .orElseGet(() -> categoryRepository.save(new Category(req.getCategory())));
            n.setCategory(cat);
        }
        n.setPinned(req.isPinned());
        if (req.getCollaboratorIds() != null) {
            for (Long uid : req.getCollaboratorIds()) {
                User u = userRepository.findById(uid).orElseThrow(() -> new NoSuchElementException("User not found: " + uid));
                n.getCollaborators().add(u);
                u.getNotes().add(n);
            }
        }
        Note saved = noteRepository.save(n);
        return toDTO(saved);
    }

    @Transactional
    public NoteDTO updateNote(Long id, NoteRequest req) {
        Note n = noteRepository.findById(id).orElseThrow(() -> new NoSuchElementException("Note not found"));
        if (req.getTitle() != null) n.setTitle(req.getTitle());
        if (req.getContent() != null) n.setContent(req.getContent());
        if (req.getCategory() != null) {
            Category cat = categoryRepository.findByName(req.getCategory())
                    .orElseGet(() -> categoryRepository.save(new Category(req.getCategory())));
            n.setCategory(cat);
        }
        n.setPinned(req.isPinned());
        // update collaborators if provided (replace)
        if (req.getCollaboratorIds() != null) {
            // remove existing links
            for (User u : new HashSet<>(n.getCollaborators())) {
                u.getNotes().remove(n);
            }
            n.getCollaborators().clear();
            for (Long uid : req.getCollaboratorIds()) {
                User u = userRepository.findById(uid).orElseThrow(() -> new NoSuchElementException("User not found: " + uid));
                n.getCollaborators().add(u);
                u.getNotes().add(n);
            }
        }
        Note saved = noteRepository.save(n);
        return toDTO(saved);
    }

    @Transactional
    public void deleteNote(Long id) {
        Note n = noteRepository.findById(id).orElseThrow(() -> new NoSuchElementException("Note not found"));
        // clean up associations
        for (User u : new HashSet<>(n.getCollaborators())) {
            u.getNotes().remove(n);
        }
        n.getCollaborators().clear();
        noteRepository.delete(n);
    }

    @Transactional
    public NoteDTO addCollaborator(Long noteId, Long userId) {
        Note n = noteRepository.findById(noteId).orElseThrow(() -> new NoSuchElementException("Note not found"));
        User u = userRepository.findById(userId).orElseThrow(() -> new NoSuchElementException("User not found"));
        n.getCollaborators().add(u);
        u.getNotes().add(n);
        return toDTO(noteRepository.save(n));
    }

    @Transactional
    public NoteDTO removeCollaborator(Long noteId, Long userId) {
        Note n = noteRepository.findById(noteId).orElseThrow(() -> new NoSuchElementException("Note not found"));
        User u = userRepository.findById(userId).orElseThrow(() -> new NoSuchElementException("User not found"));
        n.getCollaborators().remove(u);
        u.getNotes().remove(n);
        return toDTO(noteRepository.save(n));
    }
}