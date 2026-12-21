package com.chudo.DigitalDiary.dto.student;

import com.chudo.DigitalDiary.model.StudentEducationStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class StudentUpdateDto {
    private String name;

    private String secondName;

    private int form;

    private int costPerHour;

    private String sex;

    private StudentEducationStatus status;

    private int lessonsAmount;
}