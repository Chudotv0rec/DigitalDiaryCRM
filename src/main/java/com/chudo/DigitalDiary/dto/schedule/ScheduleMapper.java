package com.chudo.DigitalDiary.dto.schedule;

import com.chudo.DigitalDiary.entity.ScheduleCellEntity;

public class ScheduleMapper {
    public static ScheduleCellDto scheduleEntityToDto (ScheduleCellEntity entity){
        return new ScheduleCellDto(
                entity.getId(),
                entity.getSubject(),
                entity.getDate(),
                entity.getStartTime(),
                entity.getEndTime(),
                entity.getStudentId(),
                entity.getTeacher().getId()
        );
    }
}
