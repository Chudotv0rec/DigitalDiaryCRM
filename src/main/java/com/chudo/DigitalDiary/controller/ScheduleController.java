package com.chudo.DigitalDiary.controller;

import com.chudo.DigitalDiary.dto.schedule.ScheduleCellCreationDto;
import com.chudo.DigitalDiary.dto.schedule.ScheduleCellDto;
import com.chudo.DigitalDiary.service.ScheduleService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/schedule")
public class ScheduleController {
    Logger logger = LoggerFactory.getLogger(ScheduleController.class);

    private final ScheduleService scheduleService;

    public ScheduleController(ScheduleService scheduleService) {
        this.scheduleService = scheduleService;
    }

    @GetMapping("/get")
    public ResponseEntity<List<ScheduleCellDto>> showTeacherScheduleById(
            Authentication authentication
    ){
        logger.info("Received request GET /schedule/get");
        List<ScheduleCellDto> schedule = scheduleService.findTeacherScheduleByAuthentication(authentication);
        return new ResponseEntity<>(schedule, HttpStatus.OK);
    }

    @PostMapping("/create")
    public ResponseEntity<ScheduleCellCreationDto> createScheduleCell(
            @RequestBody ScheduleCellCreationDto scheduleCell,
            Authentication authentication
    ){
        logger.info("Received request GET /schedule/create");
        scheduleService.createScheduleCell(scheduleCell, authentication);
        return new ResponseEntity<>(scheduleCell, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> updateScheduleCellById(
            @PathVariable Long id,
            @RequestBody ScheduleCellCreationDto cell
    ) {
        scheduleService.updateCellById(id, cell);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteScheduleCellById(
            @PathVariable Long id
    ) {
                scheduleService.deleteScheduleCellById(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}