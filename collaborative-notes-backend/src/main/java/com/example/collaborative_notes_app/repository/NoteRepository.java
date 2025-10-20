package com.example.collaborative_notes_app.repository;



import com.example.collaborative_notes_app.model.Note;
import com.example.collaborative_notes_app.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NoteRepository extends JpaRepository<Note, Long> {

    @Query("SELECT n FROM Note n JOIN n.collaborators u WHERE u.id = :userId")
    List<Note> findAllNotesByUserId(@Param("userId") Long userId);

   
    @Modifying
@Query(value = "DELETE FROM note_user WHERE user_id = :userId", nativeQuery = true)
void deleteNoteCollaborationsByUserId(@Param("userId") Long userId);

}
