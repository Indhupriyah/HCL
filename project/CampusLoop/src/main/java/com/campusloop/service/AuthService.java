
package com.campusloop.service;

import com.campusloop.dto.RegisterRequest;
import com.campusloop.dto.RegisterResponse;
import com.campusloop.dto.LoginRequest;
import com.campusloop.dto.LoginResponse;
import com.campusloop.entity.Student;
import com.campusloop.enums.Role;
import com.campusloop.enums.AccountStatus;
import com.campusloop.repository.StudentRepository;

import org.springframework.stereotype.Service;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.http.HttpStatus;
import org.springframework.dao.DataIntegrityViolationException;

import java.nio.charset.StandardCharsets;
import java.util.Locale;

@Service
public class AuthService {

    private final StudentRepository studentRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(
            StudentRepository studentRepository,
            PasswordEncoder passwordEncoder) {

        this.studentRepository = studentRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public RegisterResponse register(RegisterRequest request) {

        String email = request.getEmail()
                .trim()
                .toLowerCase(Locale.ROOT);

        String rollNumber = request.getRollNumber()
                .trim()
                .toUpperCase(Locale.ROOT);

        // Restrict registration to BIT email addresses
        if (!email.endsWith("@bitsathy.ac.in")) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "Only BIT college email addresses are allowed"
            );
        }

        // Check duplicate email
        if (studentRepository.existsByEmail(email)) {
            throw new ResponseStatusException(
                HttpStatus.CONFLICT,
                "Email is already registered"
            );
        }

        // Check duplicate roll number
        if (studentRepository.existsByRollNumber(rollNumber)) {
            throw new ResponseStatusException(
                HttpStatus.CONFLICT,
                "Roll number is already registered"
            );
        }

        // BCrypt supports a maximum of 72 password bytes
        if (request.getPassword()
                .getBytes(StandardCharsets.UTF_8).length > 72) {

            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "Password exceeds the supported length"
            );
        }

        // Convert DTO into Entity
        Student student = new Student();

        student.setRollNumber(rollNumber);
        student.setName(request.getName().trim());
        student.setEmail(email);
        student.setDepartment(request.getDepartment().trim());
        student.setYearOfStudy(request.getYearOfStudy());

        // Hash password before saving
        student.setPasswordHash(
            passwordEncoder.encode(request.getPassword())
        );

        student.setRole(Role.STUDENT);

        // Temporary setting for today's local demonstration
        student.setStatus(AccountStatus.ACTIVE);

        student.setEmailVerified(false);

        Student savedStudent;

        try {
            savedStudent = studentRepository.saveAndFlush(student);
        } catch (DataIntegrityViolationException exception) {
            throw new ResponseStatusException(
                HttpStatus.CONFLICT,
                "Registration conflicts with an existing record"
            );
        }

        // Return safe information
        return new RegisterResponse(
            savedStudent.getStudentId(),
            savedStudent.getName(),
            savedStudent.getEmail(),
            savedStudent.getRollNumber(),
            savedStudent.getDepartment(),
            savedStudent.getYearOfStudy(),
            savedStudent.getStatus(),
            savedStudent.isEmailVerified(),
            "Registration successful"
        );
    }

    @Transactional(readOnly = true)
    public Student authenticate(LoginRequest request) {

        String email = request.getEmail()
                .trim()
                .toLowerCase(Locale.ROOT);

        Student student = studentRepository.findByEmail(email)
                .orElseThrow(() ->
                    new ResponseStatusException(
                        HttpStatus.UNAUTHORIZED,
                        "Invalid email or password"
                    )
                );

        if (request.getPassword()
                .getBytes(StandardCharsets.UTF_8).length > 72
                || !passwordEncoder.matches(
                    request.getPassword(),
                    student.getPasswordHash()
                )) {

            throw new ResponseStatusException(
                HttpStatus.UNAUTHORIZED,
                "Invalid email or password"
            );
        }

        if (student.getStatus() != AccountStatus.ACTIVE) {
            throw new ResponseStatusException(
                HttpStatus.FORBIDDEN,
                "Account is not active"
            );
        }

        return student;
    }

    @Transactional(readOnly = true)
    public LoginResponse getCurrentStudent(String email) {

        Student student = studentRepository.findByEmail(email)
                .orElseThrow(() ->
                    new ResponseStatusException(
                        HttpStatus.UNAUTHORIZED,
                        "Student not found"
                    )
                );

        if (student.getStatus() != AccountStatus.ACTIVE) {
            throw new ResponseStatusException(
                HttpStatus.FORBIDDEN,
                "Account is not active"
            );
        }

        return createLoginResponse(
            student,
            "Student details retrieved"
        );
    }

    public LoginResponse createLoginResponse(
            Student student,
            String message) {

        return new LoginResponse(
            student.getStudentId(),
            student.getName(),
            student.getEmail(),
            student.getRole(),
            student.isEmailVerified(),
            message
        );
    }
}
