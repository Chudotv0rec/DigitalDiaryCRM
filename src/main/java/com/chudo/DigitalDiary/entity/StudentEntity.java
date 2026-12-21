package com.chudo.DigitalDiary.entity;

import com.chudo.DigitalDiary.dto.student.StudentCreationDto;
import com.chudo.DigitalDiary.model.Role;
import com.chudo.DigitalDiary.model.StudentEducationStatus;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@NoArgsConstructor
@Getter
@Setter
@DiscriminatorValue("STUDENT")
public class StudentEntity extends UserEntity {
    private String name;

    private String secondName;

    private int form;

    private String sex;

    private int lessonsAmount;

    private int costPerHour;

    private StudentEducationStatus educationStatus;

    @OneToMany(mappedBy = "student",
            cascade = CascadeType.ALL,
            orphanRemoval = true)
    private List<NoteEntity> notesList;

    @OneToMany(mappedBy = "student",
            cascade = CascadeType.ALL,
            orphanRemoval = true)
    private List<ContactEntity> contactsList;

    @OneToMany(mappedBy = "student",
            cascade = CascadeType.ALL,
            orphanRemoval = true)
    private List<LessonEntity> lessonsList;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "teacher_id")
    @JsonIgnore
    private TeacherEntity teacher;

    public StudentEntity(
            String username,
            String password,
            Role role
    ) {
        super(username, password, role);
    }

    public StudentEntity(
            String username,
            String password,
            Role role,
            TeacherEntity teacher,
            StudentCreationDto student) {
        super(username, password, role);
        this.teacher = teacher;
        this.name = student.getName();
        this.secondName = student.getSecondName();
        this.form = student.getForm();
        this.sex = student.getSex();
        this.lessonsAmount = 0;
        this.costPerHour = student.getCostPerHour();
        this.educationStatus = StudentEducationStatus.TRIAL;
        this.contactsList = new ArrayList<>();
        this.lessonsList = new ArrayList<>();
        this.notesList = new ArrayList<>();
    }
}
