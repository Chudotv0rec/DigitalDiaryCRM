package com.chudo.DigitalDiary.repository;

import com.chudo.DigitalDiary.entity.UserEntity;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<UserEntity, Long> {

    Optional<UserEntity> findByUsername(@NotBlank String s);

    boolean existsByUsername(String username);
}

