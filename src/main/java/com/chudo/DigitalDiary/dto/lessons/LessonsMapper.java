package com.chudo.DigitalDiary.dto.lessons;

import com.chudo.DigitalDiary.entity.LessonEntity;

public class LessonsMapper {
    public static LessonDto lessonsEntityToDto(LessonEntity entity){
        return new LessonDto(
                entity.getId(),
                entity.getDate(),
                entity.getSubject(),
                entity.getTopic(),
                entity.getDescription(),
                entity.getCost(),
                entity.getHomework(),
                entity.getStudent().getId()
        );
    }
}
