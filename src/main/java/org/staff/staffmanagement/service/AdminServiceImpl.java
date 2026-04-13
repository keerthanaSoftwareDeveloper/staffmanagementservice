package org.staff.staffmanagement.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.staff.staffmanagement.common.APIResponse;
import org.staff.staffmanagement.dto.AdminLoginRequest;
import org.staff.staffmanagement.dto.AdminRegisterRequest;
import org.staff.staffmanagement.dto.AuthResponse;
import org.staff.staffmanagement.dto.ForgotPasswordRequest;
import org.staff.staffmanagement.entity.Admin;
import org.staff.staffmanagement.entity.Staff;
import org.staff.staffmanagement.repository.AdminRepository;
import org.staff.staffmanagement.security.JwtUtil;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class AdminServiceImpl implements AdminService {

    @Autowired
    private AdminRepository adminRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private NotificationService notificationService;

    @Override
    public AuthResponse login(AdminLoginRequest request) {

        Admin admin = adminRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!passwordEncoder.matches(request.getPassword(), admin.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }

        String token = JwtUtil.generateToken(admin.getUsername(), admin.getRole());

        return new AuthResponse(token, "Admin login successful", admin.getUsername());
    }

    @Override
    public APIResponse<Void> register(AdminRegisterRequest request) {

        if (adminRepository.findByEmail(request.getEmail()).isPresent()) {
            return new APIResponse<>(400, "Email already exists", null);
        }
        Admin admin = new Admin();
        admin.setUsername(request.getUsername());
        admin.setPassword(passwordEncoder.encode(request.getPassword()));
        admin.setEmail(request.getEmail());
        admin.setRole("ADMIN");
        admin.setCreatedAt(LocalDateTime.now());
        adminRepository.save(admin);

        return new APIResponse<>(201, "Admin registration successful", null);
    }

    @Override
    public Optional<Admin> findById(Long id) {
        return adminRepository.findById(id);
    }

    @Override
    public APIResponse<Void> forgotPassword(ForgotPasswordRequest request) {
        Optional<Admin> adminOpt = adminRepository.findByEmail(request.getEmail());
        if (adminOpt.isPresent()) {
            Admin admin = adminOpt.get();
            // Send email
            notificationService.sendEmail(admin.getEmail(), "Password Reset", "Your password reset link: ...");
            // Send SMS if phone is available
//            if (admin.getPhone() != null && !admin.getPhone().isEmpty()) {
//                notificationService.sendSms(admin.getPhone(), "Your password reset code: 123456");  // Example
//            }
            return new APIResponse<>(200, "Password reset notification sent", null);
        }
        return new APIResponse<>(404, "Email not found", null);
    }
}
