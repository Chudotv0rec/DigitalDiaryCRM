package com.chudo.DigitalDiary.dto.student;

import com.chudo.DigitalDiary.dto.lessons.LessonDto;
import com.chudo.DigitalDiary.dto.lessons.LessonsMapper;
import com.chudo.DigitalDiary.dto.note.NoteDto;
import com.chudo.DigitalDiary.dto.note.NoteMapper;
import com.chudo.DigitalDiary.entity.*;
import com.chudo.DigitalDiary.model.StudentEducationStatus;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;
import java.util.stream.Collectors;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class StudentAllDataDto {
    private Long id;

    private String name;

    private String secondName;

    private int form;

    private String sex;

    private int lessonsAmount;

    private int costPerHour;

    private StudentEducationStatus educationStatus;

    private List<NoteDto> notesList;

    private List<LessonDto> lessonsList;

    public StudentAllDataDto(StudentEntity studentEntity) {
        this.id = studentEntity.getId();
        this.name = studentEntity.getName();
        this.secondName = studentEntity.getSecondName();
        this.form = studentEntity.getForm();
        this.sex = studentEntity.getSex();
        this.lessonsAmount = studentEntity.getLessonsAmount();
        this.costPerHour = studentEntity.getCostPerHour();
        this.educationStatus = studentEntity.getEducationStatus();
        this.notesList = studentEntity.getNotesList()
                .stream()
                .map(e -> NoteMapper.noteEntityToDto(e))
                .collect(Collectors.toList());
        this.lessonsList = studentEntity.getLessonsList()
                .stream()
                .map(e -> LessonsMapper.lessonsEntityToDto(e))
                .collect(Collectors.toList());
    }

    //TODO
    //private List<ContactDto> contactsList;
}
