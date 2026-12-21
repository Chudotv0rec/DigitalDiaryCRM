package com.chudo.DigitalDiary.repository;

import com.chudo.DigitalDiary.entity.LessonEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LessonsRepository extends JpaRepository<LessonEntity, Long> {

    List<LessonEntity> findAllByStudentId(long studentId);
}
