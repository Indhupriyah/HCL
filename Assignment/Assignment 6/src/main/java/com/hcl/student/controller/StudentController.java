package com.hcl.student.controller;

import com.hcl.student.dto.StudentPatchRequest;
import com.hcl.student.dto.StudentRequest;
import com.hcl.student.dto.StudentResponse;
import com.hcl.student.service.StudentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
@Tag(name = "Students", description = "Operations for managing student records")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping
    @Operation(summary = "Get all students")
    public List<StudentResponse> getAllStudents() {
        return studentService.getAllStudents();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get a student by ID")
    public StudentResponse getStudentById(@PathVariable Long id) {
        return studentService.getStudentById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Create a student")
    public StudentResponse createStudent(@Valid @RequestBody StudentRequest request) {
        return studentService.createStudent(request);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Replace all editable fields of a student")
    public StudentResponse updateStudent(
            @PathVariable Long id,
            @Valid @RequestBody StudentRequest request) {
        return studentService.updateStudent(id, request);
    }

    @PatchMapping("/{id}")
    @Operation(summary = "Update selected student fields")
    public StudentResponse patchStudent(
            @PathVariable Long id,
            @Valid @RequestBody StudentPatchRequest request) {
        return studentService.patchStudent(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Delete a student")
    public void deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
    }
}
