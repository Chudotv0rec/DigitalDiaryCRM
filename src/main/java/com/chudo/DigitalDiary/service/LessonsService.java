package com.chudo.DigitalDiary.service;

import com.chudo.DigitalDiary.dto.lessons.LessonCreationDto;
import com.chudo.DigitalDiary.dto.lessons.LessonDto;
import com.chudo.DigitalDiary.dto.lessons.LessonsMapper;
import com.chudo.DigitalDiary.entity.LessonEntity;
import com.chudo.DigitalDiary.entity.StudentEntity;
import com.chudo.DigitalDiary.repository.LessonsRepository;
import com.chudo.DigitalDiary.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class LessonsService {

    private final LessonsRepository lessonsRepository;
    private final StudentRepository studentRepository;

    public LessonsService(
            LessonsRepository lessonsRepository,
            StudentRepository studentRepository) {
        this.lessonsRepository = lessonsRepository;
        this.studentRepository = studentRepository;
    }

    public List<LessonDto> findAllLessonsByStudentId(long studentId) {
        List<LessonEntity> lessonsList = lessonsRepository.findAllByStudentId(studentId);
        List<LessonDto> lessons = lessonsList
                .stream()
                .map(LessonsMapper::lessonsEntityToDto)
                .collect(Collectors.toList());
        return lessons;
    }

    public void createLesson(LessonCreationDto lesson) {
        StudentEntity student
                = studentRepository.findById(lesson.getStudentId()).get();
        student.setLessonsAmount(student.getLessonsAmount() - 1);
        LessonEntity lessonEntity = new LessonEntity(
                lesson.getDate(),
                lesson.getSubject(),
                lesson.getTopic(),
                lesson.getDescription(),
                lesson.getCost(),
                lesson.getHomework(),
                student
        );

        studentRepository.save(student);
        lessonsRepository.save(lessonEntity);
    }

    public void deleteLessonById(Long id) {
        lessonsRepository.deleteById(id);
    }
}
