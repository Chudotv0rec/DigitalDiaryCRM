package com.chudo.DigitalDiary.controller;

import com.chudo.DigitalDiary.dto.lessons.LessonCreationDto;
import com.chudo.DigitalDiary.dto.lessons.LessonDto;
import com.chudo.DigitalDiary.service.LessonsService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/lessons")
public class LessonsController {
    Logger logger = LoggerFactory.getLogger(LessonsController.class);

    private final LessonsService lessonsService;

    public LessonsController(LessonsService lessonsService) {
        this.lessonsService = lessonsService;
    }

    @GetMapping("/{studentId}")
    public ResponseEntity<List<LessonDto>> findAllLessonsByStudentId(
            @PathVariable long studentId
    ){
        logger.info("Received GET request /lessons/{}", studentId);
        List<LessonDto> lessons = lessonsService.findAllLessonsByStudentId(studentId);
        return new ResponseEntity<>(lessons, HttpStatus.OK);
    }

    @PostMapping("/create")
    public ResponseEntity<LessonCreationDto> createNewLesson(
            @RequestBody LessonCreationDto lesson
    ){
        logger.info("Received POST request /lessons/create");
        lessonsService.createLesson(lesson);
        return new ResponseEntity<>(lesson, HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<LessonDto> deleteLessonById(
            @PathVariable Long id
    ){
        logger.info("Received DELETE request /lessons/{}", id);
        lessonsService.deleteLessonById(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
