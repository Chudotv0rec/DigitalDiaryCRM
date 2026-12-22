package com.chudo.DigitalDiary.service;

import com.chudo.DigitalDiary.dto.schedule.ScheduleCellCreationDto;
import com.chudo.DigitalDiary.dto.schedule.ScheduleCellDto;
import com.chudo.DigitalDiary.dto.schedule.ScheduleMapper;
import com.chudo.DigitalDiary.entity.ScheduleCellEntity;
import com.chudo.DigitalDiary.entity.UserEntity;
import com.chudo.DigitalDiary.repository.ScheduleRepository;
import com.chudo.DigitalDiary.repository.TeacherRepository;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ScheduleService {

    private final ScheduleRepository scheduleRepository;
    private final TeacherRepository teacherRepository;

    public ScheduleService(
            ScheduleRepository scheduleRepository,
            TeacherRepository teacherRepository) {
        this.scheduleRepository = scheduleRepository;
        this.teacherRepository = teacherRepository;
    }

    public List<ScheduleCellDto> findTeacherScheduleByAuthentication(Authentication authentication) {
        UserEntity user = (UserEntity) authentication.getPrincipal();
        List<ScheduleCellDto> schedule =
                scheduleRepository.findAllByTeacherId(user.getId())
                        .stream()
                        .map(ScheduleMapper::scheduleEntityToDto)
                        .collect(Collectors.toList());
        return schedule;
    }

    public void createScheduleCell(
            ScheduleCellCreationDto scheduleCell,
            Authentication authentication) {
        UserEntity user = (UserEntity) authentication.getPrincipal();
        ScheduleCellEntity scheduleCellEntity = new ScheduleCellEntity(
                scheduleCell.getSubject(),
                scheduleCell.getDate(),
                scheduleCell.getStartTime(),
                scheduleCell.getEndTime(),
                scheduleCell.getStudentId(),
                teacherRepository.findById(user.getId()).get()
        );
        scheduleRepository.save(scheduleCellEntity);
    }

    public void deleteScheduleCellById(Long id) {
        scheduleRepository.deleteById(id);
    }

    public void updateCellById(Long id, ScheduleCellCreationDto cell) {
        Optional<ScheduleCellEntity> cellEntity = scheduleRepository.findById(id);
        cellEntity.get().setDate(cell.getDate());
        cellEntity.get().setSubject(cell.getSubject());
        cellEntity.get().setStudentId(cell.getStudentId());
        cellEntity.get().setStartTime(cell.getStartTime());
        cellEntity.get().setEndTime(cell.getEndTime());
        scheduleRepository.save(cellEntity.get());
    }
}
