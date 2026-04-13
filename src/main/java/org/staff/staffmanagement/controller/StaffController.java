package org.staff.staffmanagement.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.staff.staffmanagement.common.APIResponse;
import org.staff.staffmanagement.dto.*;
import org.staff.staffmanagement.entity.Staff;
import org.staff.staffmanagement.service.StaffService;

import java.util.List;
import java.util.Optional;
@RestController
@RequestMapping("/staff")
@CrossOrigin(origins = "http://localhost:4200")
public class StaffController {

    @Autowired
    private StaffService staffService;

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody LoginRequest request) {
        AuthResponse response = staffService.login(request);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/register")
    public ResponseEntity<APIResponse<Void>> register(@RequestBody RegisterRequest request) {
        APIResponse<Void> response = staffService.register(request);
        return ResponseEntity.status(response.getStatusCode()).body(response);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<APIResponse<Void>> update(@PathVariable Long id, @RequestBody UpdateRequest request) {
        APIResponse<Void> response = staffService.update(id, request);
        return ResponseEntity.status(response.getStatusCode()).body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<APIResponse<Staff>> findById(@PathVariable Long id) {
        Optional<Staff> staff = staffService.findById(id);
        if (staff.isPresent()) {
            APIResponse<Staff> response = new APIResponse<>(200, "Success", staff.get());
            return ResponseEntity.ok(response);
        } else {
            APIResponse<Staff> response = new APIResponse<>(404, "Staff not found", null);
            return ResponseEntity.status(404).body(response);
        }
    }

    @GetMapping("/list")
    public ResponseEntity<APIResponse<List<Staff>>> findAll() {
        APIResponse<List<Staff>> response = staffService.findAll();
        return ResponseEntity.ok(response);
    }

    @PostMapping("/forgot-password")
    public ResponseEntity<APIResponse<Void>> forgotPassword(@RequestBody ForgotPasswordRequest request) {
        APIResponse<Void> response = staffService.forgotPassword(request);
        return ResponseEntity.status(response.getStatusCode()).body(response);
    }
}
