package com.chudo.DigitalDiary.service;

import com.chudo.DigitalDiary.dto.note.NoteCreationDto;
import com.chudo.DigitalDiary.dto.note.NoteDto;
import com.chudo.DigitalDiary.entity.NoteEntity;
import com.chudo.DigitalDiary.repository.NotesRepository;
import com.chudo.DigitalDiary.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NoteService {

    private final NotesRepository notesRepository;
    private final StudentRepository studentRepository;

    public NoteService(
            NotesRepository notesRepository,
            StudentRepository studentRepository) {
        this.notesRepository = notesRepository;
        this.studentRepository = studentRepository;
    }

    public List<NoteEntity> findAllNotesByStudentId(Long studentId) {
        return notesRepository.findAllByStudentId(studentId);
    }

    public void createNewNote(NoteCreationDto note) {
        NoteEntity noteEntity = new NoteEntity(
                note.getCreationDate(),
                note.getText(),
                studentRepository.findById(note.getStudentId()).get()
        );
        notesRepository.save(noteEntity);
    }

    public NoteDto noteEntityToDto(NoteEntity entity){
        return new NoteDto(
                entity.getId(),
                entity.getCreationDate(),
                entity.getText()
                );
    }

    public void deleteNoteById(Long id) {
        notesRepository.deleteById(id);
    }
}
