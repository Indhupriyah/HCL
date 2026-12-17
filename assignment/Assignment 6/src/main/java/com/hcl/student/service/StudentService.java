package com.hcl.student.service;

import com.hcl.student.dto.StudentPatchRequest;
import com.hcl.student.dto.StudentRequest;
import com.hcl.student.dto.StudentResponse;
import com.hcl.student.entity.Student;
import com.hcl.student.exception.StudentNotFoundException;
import com.hcl.student.repository.StudentRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Transactional(readOnly = true)
    public List<StudentResponse> getAllStudents() {
        return studentRepository.findAll()
                .stream()
                .map(StudentResponse::from)
                .toList();
    }

    @Transactional(readOnly = true)
    public StudentResponse getStudentById(Long id) {
        return StudentResponse.from(findStudent(id));
    }

    public StudentResponse createStudent(StudentRequest request) {
        if (studentRepository.existsByEmail(request.getEmail())) {
            throw new DataIntegrityViolationException("Email is already registered");
        }

        Student student = new Student(
                request.getName(),
                request.getEmail(),
                request.getDepartment()
        );
        return StudentResponse.from(studentRepository.save(student));
    }

    public StudentResponse updateStudent(Long id, StudentRequest request) {
        Student student = findStudent(id);
        if (!student.getEmail().equals(request.getEmail())
                && studentRepository.existsByEmail(request.getEmail())) {
            throw new DataIntegrityViolationException("Email is already registered");
        }

        student.setName(request.getName());
        student.setEmail(request.getEmail());
        student.setDepartment(request.getDepartment());
        return StudentResponse.from(studentRepository.save(student));
    }

    public StudentResponse patchStudent(Long id, StudentPatchRequest request) {
        Student student = findStudent(id);

        if (request.getName() == null && request.getEmail() == null
                && request.getDepartment() == null) {
            throw new IllegalArgumentException("Provide at least one field to update");
        }

        if (request.getName() != null) student.setName(request.getName());

        if (request.getEmail() != null) {
            if (!student.getEmail().equals(request.getEmail())
                    && studentRepository.existsByEmail(request.getEmail())) {
                throw new DataIntegrityViolationException("Email is already registered");
            }
            student.setEmail(request.getEmail());
        }

        if (request.getDepartment() != null) {
            student.setDepartment(request.getDepartment());
        }

        return StudentResponse.from(studentRepository.save(student));
    }

    public void deleteStudent(Long id) {
        Student student = findStudent(id);
        studentRepository.delete(student);
    }

    private Student findStudent(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(id));
    }
}
