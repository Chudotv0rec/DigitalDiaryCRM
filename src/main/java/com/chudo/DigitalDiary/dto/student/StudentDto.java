package com.chudo.DigitalDiary.dto.student;

import com.chudo.DigitalDiary.entity.StudentEntity;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class StudentDto {
    private Long id;

    private String name;

    private String secondName;

    private int form;

    private String sex;

    public StudentDto(StudentEntity studentEntity) {
        this.id = studentEntity.getId();
        this.name = studentEntity.getName();
        this.secondName = studentEntity.getSecondName();
        this.form = studentEntity.getForm();
        this.sex = studentEntity.getSex();
    }
}
