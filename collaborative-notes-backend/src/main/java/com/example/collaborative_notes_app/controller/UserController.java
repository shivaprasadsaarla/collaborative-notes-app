package com.example.collaborative_notes_app.controller;

import com.example.collaborative_notes_app.dto.NoteDTO;
import com.example.collaborative_notes_app.dto.UserDTO;
import com.example.collaborative_notes_app.dto.UserWithNotesDTO;
import com.example.collaborative_notes_app.model.User;
import com.example.collaborative_notes_app.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {
    
    @Autowired
    private UserService userService;

    @GetMapping("/{id}/notes")
public ResponseEntity<UserWithNotesDTO> getUserWithNotes(@PathVariable Long id) {
    return ResponseEntity.ok(userService.getUserWithNotes(id));
}

    @GetMapping
    public List<UserDTO> all() {
        return userService.getAllUsers();
    }

    @GetMapping("/{id}")
    public UserDTO get(@PathVariable Long id) {
        return userService.getUserById(id);
    }

    @PostMapping
    public ResponseEntity<UserDTO> create(@RequestBody User user) {
        return ResponseEntity.ok(userService.createUser(user));
    }
    


}