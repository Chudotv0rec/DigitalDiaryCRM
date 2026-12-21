package com.chudo.DigitalDiary.dto.student;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class StudentCreationDto {
    private String name;

    private String secondName;

    private int form;

    private String sex;

    private int costPerHour;
}
