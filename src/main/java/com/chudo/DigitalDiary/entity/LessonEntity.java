package com.chudo.DigitalDiary.entity;

import com.chudo.DigitalDiary.model.Subject;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.text.SimpleDateFormat;
import java.time.LocalDate;

@Entity
@Table(name = "lessons")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class LessonEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private LocalDate date;

    private Subject subject;

    private String topic;

    private String description;

    private int cost;

    private String homework;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "student_id")
    private StudentEntity student;

    public LessonEntity(
            LocalDate date, Subject subject,
            String topic, String description,
            int cost, String homework,
            StudentEntity student
    ) {
        this.date = date;
        this.subject = subject;
        this.topic = topic;
        this.description = description;
        this.cost = cost;
        this.homework = homework;
        this.student = student;
        student.getLessonsList().add(this);
    }
}
