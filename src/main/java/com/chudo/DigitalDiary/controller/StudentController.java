package com.chudo.DigitalDiary.controller;

import com.chudo.DigitalDiary.dto.student.*;
import com.chudo.DigitalDiary.entity.StudentEntity;
import com.chudo.DigitalDiary.service.StudentService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/students")
public class StudentController {
    Logger logger = LoggerFactory.getLogger(StudentController.class);
    private final StudentService studentService;

    public StudentController(StudentService studentService){
        this.studentService = studentService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<StudentAllDataDto> getStudentById(@PathVariable Long id) {
        logger.info("Received GET request /students/get");
        Optional<StudentEntity> studentEntity = studentService.getStudentById(id);
        StudentAllDataDto student = studentService.studentEntityToAllDataDto(studentEntity.get());
        return new ResponseEntity<>(student, HttpStatus.OK);
    }

    @GetMapping("/all")
    public ResponseEntity<List<StudentDto>> getAllStudents(
            Authentication authentication
    ) {
        logger.info("Received GET request /students/all");
        List<StudentEntity> studentEntityList = studentService.getAllStudentsByTeacher(authentication);
        List<StudentDto> studentList = studentEntityList.stream()
                .map(studentService::studentEntityToDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(studentList);
    }

    @PutMapping("/{id}")
    public ResponseEntity<StudentUpdateDto> updateStudentById(@PathVariable Long id,
                                                           @RequestBody StudentUpdateDto student) {
        logger.info("Received PUT request /students/{}", id);
        studentService.updateStudent(id, student);
        return new ResponseEntity<>(student, HttpStatus.OK);
    }

    @PostMapping("/create")
    public ResponseEntity<StudentCreationResponseDto> createNewStudent(
            @RequestBody StudentCreationDto studentCreationDto,
            Authentication authentication) {
        logger.info("Received POST request /students/create");
        StudentCreationResponseDto response
                = studentService.createNewStudent(authentication, studentCreationDto);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
}