package org.staff.staffmanagement.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.staff.staffmanagement.common.APIResponse;
import org.staff.staffmanagement.dto.AdminLoginRequest;
import org.staff.staffmanagement.dto.AdminRegisterRequest;
import org.staff.staffmanagement.dto.AuthResponse;
import org.staff.staffmanagement.dto.ForgotPasswordRequest;
import org.staff.staffmanagement.dto.RegisterRequest;
import org.staff.staffmanagement.entity.Admin;
import org.staff.staffmanagement.service.AdminService;
import org.staff.staffmanagement.service.StaffService;

import java.util.Optional;

@RestController
//@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/staff/admin")
public class AdminController {

    @Autowired
    private AdminService adminService;

    @Autowired
    private StaffService staffService;

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody AdminLoginRequest request) {
        AuthResponse response = adminService.login(request);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/register")
    public ResponseEntity<APIResponse<Void>> register(@RequestBody AdminRegisterRequest request) {
        APIResponse<Void> response = adminService.register(request);
        return ResponseEntity.status(response.getStatusCode()).body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<APIResponse<Admin>> findById(@PathVariable Long id) {
        Optional<Admin> admin = adminService.findById(id);
        if (admin.isPresent()) {
            APIResponse<Admin> response = new APIResponse<>(200, "Success", admin.get());
            return ResponseEntity.ok(response);
        } else {
            APIResponse<Admin> response = new APIResponse<>(404, "Admin not found", null);
            return ResponseEntity.status(404).body(response);
        }
    }


    @PostMapping("/forgot-password")
    public ResponseEntity<APIResponse<Void>> forgotPassword(@RequestBody ForgotPasswordRequest request) {
        APIResponse<Void> response = adminService.forgotPassword(request);
        return ResponseEntity.status(response.getStatusCode()).body(response);
    }

    @PostMapping("/add-staff")
    public ResponseEntity<APIResponse<Void>> addStaff(@RequestBody RegisterRequest request) {
        APIResponse<Void> response = staffService.register(request);
        return ResponseEntity.status(response.getStatusCode()).body(response);
    }
}
