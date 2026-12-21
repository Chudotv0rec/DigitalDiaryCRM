package com.chudo.DigitalDiary.service;

import com.chudo.DigitalDiary.entity.TeacherEntity;
import com.chudo.DigitalDiary.repository.TeacherRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class TeacherService {
    TeacherRepository teacherRepository;

    public TeacherService(TeacherRepository teacherRepository) {
        this.teacherRepository = teacherRepository;
    }

    public Optional<TeacherEntity> findTeacherById(Long id) {
        return teacherRepository.findById(id);
    }
}
