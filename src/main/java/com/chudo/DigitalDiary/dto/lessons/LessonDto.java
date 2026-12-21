package com.chudo.DigitalDiary.dto.lessons;

import com.chudo.DigitalDiary.model.Subject;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class LessonDto {
    private Long id;

    private LocalDate date;

    private Subject subject;

    private String topic;

    private String description;

    private int cost;

    private String homework;

    private Long studentId;
}
