package org.staff.staffmanagement.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "staff")
@Data
public class Staff {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String username;

    @Column(nullable = false)
    private String password;

    @Column(nullable = false)
    private String email;

    private String firstName;
    private String lastName;
    private String phone;
    private String department;
    private String presentAddress;
    private String permanentAddress;
    private Double salary;
    private String gender;
    private Integer experience;
    private String dateOfBirth;
    private String profileImage;

    @CreationTimestamp
    private LocalDateTime createdAt;

    private String role = "STAFF";

}
