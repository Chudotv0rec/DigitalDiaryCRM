package com.chudo.DigitalDiary.entity;

import com.chudo.DigitalDiary.model.Role;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("PARENT")
public class ParentEntity extends UserEntity{
    private String name;

    private String surname;

    public ParentEntity(
            String username,
            String password,
            Role role
    ) {
        super(username, password, role);
    }

    public ParentEntity() {
    }
}
