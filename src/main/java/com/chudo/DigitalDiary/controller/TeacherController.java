package com.chudo.DigitalDiary.controller;

import com.chudo.DigitalDiary.dto.teacher.TeacherDto;
import com.chudo.DigitalDiary.entity.TeacherEntity;
import com.chudo.DigitalDiary.entity.UserEntity;
import com.chudo.DigitalDiary.service.TeacherService;
import com.chudo.DigitalDiary.service.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/teacher")
public class TeacherController {
    Logger logger = LoggerFactory.getLogger(TeacherController.class);

    private TeacherService teacherService;
    private UserService userService;

    public TeacherController(
            TeacherService teacherService,
            UserService userService) {
        this.teacherService = teacherService;
        this.userService = userService;
    }

    @GetMapping("/info")
    public ResponseEntity<TeacherDto> showTeacherData(
            Authentication authentication
    ) {
        logger.info("Received GET request /api/teacher/info");
        UserEntity user = (UserEntity) authentication.getPrincipal();
        Optional<TeacherEntity> teacherEntity = teacherService.findTeacherById(user.getId());
        TeacherDto teacher = new TeacherDto(
                user.getUsername(),
                teacherEntity.get().getName(),
                teacherEntity.get().getSurname()
        );
        return new ResponseEntity<>(teacher, HttpStatus.OK);
    }
}
