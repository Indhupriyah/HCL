package com.hcl.student.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;

public class StudentPatchRequest {

    @Size(min = 2, max = 100, message = "Name must contain 2 to 100 characters")
    private String name;

    @Email(message = "Enter a valid email address")
    @Size(max = 150, message = "Email cannot exceed 150 characters")
    private String email;

    @Size(max = 80, message = "Department cannot exceed 80 characters")
    private String department;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
}
