package com.example.collaborative_notes_app.repository;

import com.example.collaborative_notes_app.model.Note;
import com.example.collaborative_notes_app.model.User;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.*;
@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
@Query("SELECT u FROM User u LEFT JOIN FETCH u.notes WHERE u.id = :userId")
List<Note> findAllNotesByUserId(Long userId);



}
