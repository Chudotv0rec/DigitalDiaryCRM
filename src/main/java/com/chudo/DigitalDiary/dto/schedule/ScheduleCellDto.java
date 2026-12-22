package com.chudo.DigitalDiary.dto.schedule;

import com.chudo.DigitalDiary.model.Subject;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ScheduleCellDto {
    private Long id;

    private Subject subject;

    private LocalDate date;

    private LocalTime startTime;

    private LocalTime endTime;

    private Long studentId;

    private Long teacherId;
}