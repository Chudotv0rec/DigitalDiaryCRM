package com.chudo.DigitalDiary.repository;

import com.chudo.DigitalDiary.entity.ScheduleCellEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ScheduleRepository extends JpaRepository<ScheduleCellEntity, Long> {

    List<ScheduleCellEntity> findAllByTeacherId(Long teacherId);
}