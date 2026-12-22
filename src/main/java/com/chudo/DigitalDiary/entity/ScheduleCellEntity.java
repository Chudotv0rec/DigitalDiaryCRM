package com.chudo.DigitalDiary.entity;

import com.chudo.DigitalDiary.model.Subject;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "schedule")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ScheduleCellEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private Subject subject;

    private LocalDate date;

    private LocalTime startTime;

    private LocalTime endTime;

    private Long studentId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "teacher_id")
    private TeacherEntity teacher;

    public ScheduleCellEntity(
            Subject subject,
            LocalDate date, LocalTime startTime,
            LocalTime endTime, Long studentId,
            TeacherEntity teacher) {
        this.subject = subject;
        this.date = date;
        this.startTime = startTime;
        this.endTime = endTime;
        this.studentId = studentId;
        this.teacher = teacher;
    }
}
