package com.hcl.assignment8.service;

import com.hcl.assignment8.dto.StudentRequest;
import com.hcl.assignment8.model.Student;
import com.hcl.assignment8.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    private final StudentRepository studentRepository;
    private final GradeCalculator gradeCalculator;

    public StudentService(StudentRepository studentRepository, GradeCalculator gradeCalculator) {
        this.studentRepository = studentRepository;
        this.gradeCalculator = gradeCalculator;
    }

    public Student createStudent(StudentRequest request) {
        String grade = gradeCalculator.calculateGrade(request.marks());
        Student student = new Student(null, request.name().trim(), request.marks(), grade);
        return studentRepository.save(student);
    }

    public Student getStudent(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(id));
    }

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }
}
