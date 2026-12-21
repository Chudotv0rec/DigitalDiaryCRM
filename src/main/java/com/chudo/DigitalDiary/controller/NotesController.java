package com.chudo.DigitalDiary.controller;

import com.chudo.DigitalDiary.dto.note.NoteCreationDto;
import com.chudo.DigitalDiary.dto.note.NoteDto;
import com.chudo.DigitalDiary.entity.NoteEntity;
import com.chudo.DigitalDiary.service.NoteService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/notes")
public class NotesController {
    Logger logger = LoggerFactory.getLogger(NotesController.class);

    private final NoteService notesService;

    public NotesController(NoteService notesService) {
        this.notesService = notesService;
    }

    @GetMapping("/{studentId}")
    public ResponseEntity<List<NoteDto>> showAllNotesByStudentId(@PathVariable Long studentId){
        logger.info("Received request GET /notes/{}", studentId);
        List<NoteEntity> notesList = notesService.findAllNotesByStudentId(studentId);
        List<NoteDto> notes = notesList
                .stream()
                .map(notesService::noteEntityToDto)
                .collect(Collectors.toList());
        return new ResponseEntity<>(notes, HttpStatus.OK);
    }

    @PostMapping("/create")
    public ResponseEntity<NoteCreationDto> createNewNote(@RequestBody NoteCreationDto note){
        logger.info("Received request POST /notes/create");
        notesService.createNewNote(note);
        return new ResponseEntity<>(note, HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<NoteDto> deleteNoteById(@PathVariable Long id){
        logger.info("Received request DELETE /notes/{}", id);
        notesService.deleteNoteById(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
