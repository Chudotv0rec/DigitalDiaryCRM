package com.chudo.DigitalDiary.entity;

import com.chudo.DigitalDiary.model.Role;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@NoArgsConstructor
@Getter
@Setter
@DiscriminatorValue("TEACHER")
public class TeacherEntity extends UserEntity {
    private String name;

    private String surname;

    @OneToMany(mappedBy = "teacher",
            cascade = CascadeType.ALL,
            orphanRemoval = true)
    private List<StudentEntity> students = new ArrayList<>();

    public TeacherEntity(
            String username,
            String password,
            Role role) {
        super(username, password, role);
    }
}
