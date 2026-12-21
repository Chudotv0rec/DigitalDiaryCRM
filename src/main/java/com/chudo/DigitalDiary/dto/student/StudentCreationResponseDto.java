package com.chudo.DigitalDiary.dto.student;

import com.chudo.DigitalDiary.entity.ContactEntity;
import com.chudo.DigitalDiary.entity.LessonEntity;
import com.chudo.DigitalDiary.entity.NoteEntity;
import com.chudo.DigitalDiary.entity.StudentEntity;
import com.chudo.DigitalDiary.model.StudentEducationStatus;
import jakarta.persistence.CascadeType;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class StudentCreationResponseDto {
    private Long id;

    private String username;

    private String password;

    private String name;

    private String secondName;

    private int form;

    private String sex;

    private int lessonsAmount;

    private int costPerHour;

    private StudentEducationStatus educationStatus;

    private List<NoteEntity> notesList;

    private List<ContactEntity> contactsList;

    private List<LessonEntity> lessonsList;

    public StudentCreationResponseDto(
            String username,
            String password,
            StudentEntity entity) {
        this.id = entity.getId();
        this.username = username;
        this.password = password;
        this.name = entity.getName();
        this.secondName = entity.getSecondName();
        this.form = entity.getForm();
        this.sex = entity.getSex();
        this.lessonsAmount = entity.getLessonsAmount();
        this.costPerHour = entity.getCostPerHour();
        this.educationStatus = entity.getEducationStatus();
        this.notesList = entity.getNotesList();
        this.contactsList = entity.getContactsList();
        this.lessonsList = entity.getLessonsList();
    }
}