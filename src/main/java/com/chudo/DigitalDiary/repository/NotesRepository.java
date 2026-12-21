package com.chudo.DigitalDiary.repository;

import com.chudo.DigitalDiary.entity.NoteEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NotesRepository extends JpaRepository<NoteEntity, Long> {
    List<NoteEntity> findAllByStudentId(Long studentId);
}
