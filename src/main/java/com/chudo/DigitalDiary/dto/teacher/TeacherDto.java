package com.chudo.DigitalDiary.dto.teacher;

import com.chudo.DigitalDiary.entity.TeacherEntity;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class TeacherDto {
    private String username;

    private String name;

    private String surname;
}
