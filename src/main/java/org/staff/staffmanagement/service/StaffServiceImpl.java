package org.staff.staffmanagement.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.staff.staffmanagement.common.APIResponse;
import org.staff.staffmanagement.dto.*;
import org.staff.staffmanagement.entity.Staff;
import org.staff.staffmanagement.repository.StaffRepository;
import org.staff.staffmanagement.security.JwtUtil;

import java.util.List;
import java.util.Optional;

@Service
public class StaffServiceImpl implements StaffService {

    @Autowired
    private StaffRepository staffRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private NotificationService notificationService;

    @Override
    public AuthResponse login(LoginRequest request) {
        Optional<Staff> staffOpt = staffRepository.findByUsername(request.getUsername());
        if (staffOpt.isPresent()) {
            Staff staff = staffOpt.get();
            if (passwordEncoder.matches(request.getPassword(), staff.getPassword())) {
                String token = JwtUtil.generateToken(staff.getUsername(), staff.getRole());
                return new AuthResponse(token, "Login successful", staff.getProfileImage());
            }
        }
        throw new RuntimeException("Invalid credentials");
    }

    @Override
    public APIResponse<Void> register(RegisterRequest request) {
        if (staffRepository.findByUsername(request.getUsername()).isPresent()) {
            return new APIResponse<>(400, "Username already exists", null);
        }
        if (staffRepository.findByEmail(request.getEmail()).isPresent()) {
            return new APIResponse<>(400, "Email already exists", null);
        }
        Staff staff = new Staff();
        staff.setUsername(request.getUsername());
        staff.setPassword(passwordEncoder.encode(request.getPassword()));
        staff.setEmail(request.getEmail());
        staff.setFirstName(request.getFirstName());
        staff.setLastName(request.getLastName());
        staff.setPhone(request.getPhone());  // Set phone
        staff.setDepartment(request.getDepartment());
        staff.setPresentAddress(request.getPresentAddress());
        staff.setPermanentAddress(request.getPermanentAddress());
        staff.setSalary(request.getSalary());
        staff.setGender(request.getGender());
        staff.setExperience(request.getExperience());
        staff.setDateOfBirth(String.valueOf(request.getDateOfBirth()));
        staff.setProfileImage(request.getProfileImage());
        staffRepository.save(staff);
        return new APIResponse<>(201, "Registration successful", null);
    }

    @Override
    public APIResponse<Void> update(Long id, UpdateRequest request) {
        Optional<Staff> staffOpt = staffRepository.findById(id);
        if (staffOpt.isPresent()) {
            Staff staff = staffOpt.get();
            staff.setEmail(request.getEmail());
            staff.setFirstName(request.getFirstName());
            staff.setLastName(request.getLastName());
            staff.setPhone(request.getPhone());  // Set phone
            staff.setDepartment(request.getDepartment());
            staff.setPresentAddress(request.getPresentAddress());
            staff.setPermanentAddress(request.getPermanentAddress());
            staff.setSalary(request.getSalary());
            staff.setGender(request.getGender());
            staff.setExperience(request.getExperience());
            staff.setDateOfBirth(String.valueOf(request.getDateOfBirth()));
            staff.setProfileImage(request.getProfileImage());
            staff.setRole(request.getRole());
            staffRepository.save(staff);
            return new APIResponse<>(200, "Update successful", null);
        }
        return new APIResponse<>(404, "Staff not found", null);
    }

    @Override
    public Optional<Staff> findById(Long id) {
        return staffRepository.findById(id);
    }

    @Override
    public APIResponse<List<Staff>> findAll() {
        List<Staff> staffList = staffRepository.findAll();
        return new APIResponse<>(200, "Success", staffList);
    }

    @Override
    public APIResponse<Void> forgotPassword(ForgotPasswordRequest request) {
        Optional<Staff> staffOpt = staffRepository.findByEmail(request.getEmail());
        if (staffOpt.isPresent()) {
            Staff staff = staffOpt.get();
            // Send email
            notificationService.sendEmail(staff.getEmail(), "Password Reset", "Your password reset link: ...");
            // Send SMS if phone is available
            if (staff.getPhone() != null && !staff.getPhone().isEmpty()) {
                notificationService.sendSms(staff.getPhone(), "Your password reset code: 123456");  // Example
            }
            return new APIResponse<>(200, "Password reset notification sent", null);
        }
        return new APIResponse<>(404, "Email not found", null);
    }
}
