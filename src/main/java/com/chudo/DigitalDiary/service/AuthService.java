package com.chudo.DigitalDiary.service;

import com.chudo.DigitalDiary.dto.auth.AuthResponse;
import com.chudo.DigitalDiary.dto.auth.LoginRequest;
import com.chudo.DigitalDiary.dto.auth.RegisterRequest;
import com.chudo.DigitalDiary.entity.ParentEntity;
import com.chudo.DigitalDiary.entity.StudentEntity;
import com.chudo.DigitalDiary.entity.TeacherEntity;
import com.chudo.DigitalDiary.entity.UserEntity;
import com.chudo.DigitalDiary.model.Role;
import com.chudo.DigitalDiary.repository.ParentRepository;
import com.chudo.DigitalDiary.repository.StudentRepository;
import com.chudo.DigitalDiary.repository.TeacherRepository;
import com.chudo.DigitalDiary.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final TeacherRepository teacherRepository;
    private final StudentRepository studentRepository;
    private final ParentRepository parentRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    public AuthService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            JwtService jwtService,
            AuthenticationManager authenticationManager,
            TeacherRepository teacherRepository,
            ParentRepository parentRepository,
            StudentRepository studentRepository) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
        this.authenticationManager = authenticationManager;
        this.teacherRepository = teacherRepository;
        this.parentRepository = parentRepository;
        this.studentRepository = studentRepository;
    }

    public AuthResponse register(RegisterRequest request) {

        if (userRepository.existsByUsername(request.username())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Username already registered"
            );
        }

        Role userRole = Role.USER;

        if (request.role().equals("teacher")) userRole = Role.TEACHER;
        if (request.role().equals("student")) userRole = Role.STUDENT;
        if (request.role().equals("parent")) userRole = Role.PARENT;

        UserEntity user = new UserEntity(
                request.username(),
                passwordEncoder.encode(request.password()),
                userRole
        );

        switch (userRole) {
            case TEACHER -> {
                TeacherEntity teacher = new TeacherEntity(
                        request.username(),
                        passwordEncoder.encode(request.password()),
                        userRole
                );
                teacherRepository.save(teacher);
            }
            case STUDENT -> {
                StudentEntity student = new StudentEntity(
                        request.username(),
                        passwordEncoder.encode(request.password()),
                        userRole
                );
                studentRepository.save(student);
            }
            case PARENT -> {
                ParentEntity parent = new ParentEntity(
                        request.username(),
                        passwordEncoder.encode(request.password()),
                        userRole
                );
                parentRepository.save(parent);
            }
            default -> {
                userRepository.save(user);
            }
        }

        String token = jwtService.generateToken(user);

        return new AuthResponse(
                token,
                "Bearer",
                user.getId(),
                user.getUsername(),
                user.getRole().name()
        );
    }

    public AuthResponse login(LoginRequest request) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.username(),
                        request.password()
                )
        );

        UserEntity user = userRepository.findByUsername(request.username())
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.UNAUTHORIZED,
                                "Invalid credentials"
                        )
                );

        String token = jwtService.generateToken(user);

        return new AuthResponse(
                token,
                "Bearer",
                user.getId(),
                user.getUsername(),
                user.getRole().name()
        );
    }
}

