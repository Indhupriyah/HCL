package com.hcl.assignment8.service;

import com.hcl.assignment8.dto.StudentRequest;
import com.hcl.assignment8.model.Student;
import com.hcl.assignment8.repository.StudentRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class StudentServiceTest {
    @Mock
    private StudentRepository studentRepository;

    @Mock
    private GradeCalculator gradeCalculator;

    @InjectMocks
    private StudentService studentService;

    @Test
    void createsStudentAndSavesCalculatedGrade() {
        StudentRequest request = new StudentRequest("  Anu  ", 82);
        Student savedStudent = new Student(1L, "Anu", 82, "B");

        when(gradeCalculator.calculateGrade(82)).thenReturn("B");
        when(studentRepository.save(any(Student.class))).thenReturn(savedStudent);

        Student result = studentService.createStudent(request);

        assertEquals(savedStudent, result);
        ArgumentCaptor<Student> studentCaptor = ArgumentCaptor.forClass(Student.class);
        verify(studentRepository).save(studentCaptor.capture());
        assertEquals("Anu", studentCaptor.getValue().name());
        assertEquals("B", studentCaptor.getValue().grade());
        verify(gradeCalculator).calculateGrade(82);
    }

    @Test
    void returnsStudentWhenIdExists() {
        Student student = new Student(7L, "Kavi", 91, "A");
        when(studentRepository.findById(7L)).thenReturn(Optional.of(student));

        assertEquals(student, studentService.getStudent(7L));
        verify(studentRepository).findById(7L);
    }

    @Test
    void throwsExceptionWhenStudentDoesNotExist() {
        when(studentRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(StudentNotFoundException.class,
                () -> studentService.getStudent(99L));
        verify(studentRepository).findById(99L);
    }
}
