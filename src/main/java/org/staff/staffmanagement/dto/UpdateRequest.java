package org.staff.staffmanagement.dto;

import java.time.LocalDate;

import lombok.Data;

@Data
public class UpdateRequest {
    private String email;
    private String firstName;
    private String lastName;
    private String phone;  // Added phone field
    private String department;
    private String presentAddress;
    private String permanentAddress;
    private Double salary;
    private String gender;
    private Integer experience;
    private LocalDate dateOfBirth;
    private String profileImage;
    private String role;
}
