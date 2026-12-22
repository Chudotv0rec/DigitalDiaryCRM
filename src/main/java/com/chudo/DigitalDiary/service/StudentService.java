package com.chudo.DigitalDiary.service;

import com.chudo.DigitalDiary.dto.student.*;
import com.chudo.DigitalDiary.entity.StudentEntity;
import com.chudo.DigitalDiary.entity.TeacherEntity;
import com.chudo.DigitalDiary.entity.UserEntity;
import com.chudo.DigitalDiary.model.Role;
import com.chudo.DigitalDiary.repository.StudentRepository;
import com.chudo.DigitalDiary.repository.TeacherRepository;
import com.chudo.DigitalDiary.repository.UserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
public class StudentService {
    private final StudentRepository studentRepository;
    private final TeacherRepository teacherRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public StudentService(
            StudentRepository studentRepository,
            PasswordEncoder passwordEncoder,
            UserRepository userRepository,
            TeacherRepository teacherRepository) {
        this.studentRepository = studentRepository;
        this.passwordEncoder = passwordEncoder;
        this.userRepository = userRepository;
        this.teacherRepository = teacherRepository;
    }

    public StudentCreationResponseDto createNewStudent (
            Authentication authentication,
            StudentCreationDto studentCreationDto) {
        UserEntity user = (UserEntity) authentication.getPrincipal();
        Optional<TeacherEntity> teacher = teacherRepository.findById(user.getId());

        String username = generateUniqUsername(studentCreationDto);
        String password = generateStrongPassword();
        StudentEntity studentEntity = new StudentEntity(
                username,
                passwordEncoder.encode(password),
                Role.STUDENT,
                teacher.get(),
                studentCreationDto);
        teacher.get().getStudents().add(studentEntity);
        studentRepository.save(studentEntity);
        return new StudentCreationResponseDto(
                username,
                password,
                studentEntity);
    }

    private String generateUniqUsername(StudentCreationDto studentCreationDto) {
        String username = "";
        String name = studentCreationDto.getName();
        String secondName = studentCreationDto.getSecondName();

        username = name.charAt(0) + secondName;
        username = username.toLowerCase();

        username = username.replaceAll("[^a-z0-9]", "");

        String baseUsername = username;
        int suffix = 1;
        while (userRepository.existsByUsername(username)) {
            username = baseUsername + suffix;
            suffix++;
        }

        return username;
    }

    private String generateStrongPassword() {
        String upper = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String lower = "abcdefghijklmnopqrstuvwxyz";
        String digits = "0123456789";
        String special = "!@#$%^&*";
        String all = upper + lower + digits + special;

        SecureRandom random = new SecureRandom();
        StringBuilder password = new StringBuilder();

        password.append(upper.charAt(random.nextInt(upper.length())));
        password.append(lower.charAt(random.nextInt(lower.length())));
        password.append(digits.charAt(random.nextInt(digits.length())));
        password.append(special.charAt(random.nextInt(special.length())));

        for (int i = 4; i < 8; i++) {
            password.append(all.charAt(random.nextInt(all.length())));
        }

        List<Character> chars = new ArrayList<>();
        for (char c : password.toString().toCharArray()) {
            chars.add(c);
        }
        Collections.shuffle(chars, random);

        StringBuilder result = new StringBuilder();
        for (char c : chars) {
            result.append(c);
        }

        return result.toString();
    }

    public Optional<StudentEntity> getStudentById(Long id) {
        return studentRepository.findById(id);
    }

    public StudentDto studentEntityToDto(StudentEntity studentEntity) {
        return new StudentDto(studentEntity);
    }

    public List<StudentEntity> getAllStudentsByTeacher(Authentication authentication) {
        UserEntity user = (UserEntity) authentication.getPrincipal();
        Optional<TeacherEntity> teacher = teacherRepository.findById(user.getId());
        return teacher.get().getStudents();
    }

    public void updateStudent(Long id, StudentUpdateDto student) {
        Optional<StudentEntity> studentEntity = getStudentById(id);
        studentEntity.get().setName(student.getName());
        studentEntity.get().setSecondName(student.getSecondName());
        studentEntity.get().setForm(student.getForm());
        studentEntity.get().setCostPerHour(student.getCostPerHour());
        studentEntity.get().setSex(student.getSex());
        studentEntity.get().setEducationStatus(student.getStatus());
        studentEntity.get().setLessonsAmount(student.getLessonsAmount());
        studentRepository.save(studentEntity.get());
    }

    public StudentAllDataDto studentEntityToAllDataDto(StudentEntity studentEntity) {
        return new StudentAllDataDto(studentEntity);
    }
}
