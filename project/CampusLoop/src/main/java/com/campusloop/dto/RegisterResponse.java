
package com.campusloop.dto;

import com.campusloop.enums.AccountStatus;

public class RegisterResponse {

    private Long studentId;
    private String name;
    private String email;
    private String rollNumber;
    private String department;
    private Integer yearOfStudy;
    private AccountStatus status;
    private boolean emailVerified;
    private String message;

    public RegisterResponse(
            Long studentId,
            String name,
            String email,
            String rollNumber,
            String department,
            Integer yearOfStudy,
            AccountStatus status,
            boolean emailVerified,
            String message) {

        this.studentId = studentId;
        this.name = name;
        this.email = email;
        this.rollNumber = rollNumber;
        this.department = department;
        this.yearOfStudy = yearOfStudy;
        this.status = status;
        this.emailVerified = emailVerified;
        this.message = message;
    }

    public Long getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getRollNumber() {
        return rollNumber;
    }

    public String getDepartment() {
        return department;
    }

    public Integer getYearOfStudy() {
        return yearOfStudy;
    }

    public AccountStatus getStatus() {
        return status;
    }

    public boolean isEmailVerified() {
        return emailVerified;
    }

    public String getMessage() {
        return message;
    }
}
