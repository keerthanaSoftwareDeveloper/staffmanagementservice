package org.staff.staffmanagement.service;

import org.staff.staffmanagement.common.APIResponse;
import org.staff.staffmanagement.dto.*;
import org.staff.staffmanagement.entity.Staff;

import java.util.List;
import java.util.Optional;

public interface StaffService {

    AuthResponse login(LoginRequest request);
    APIResponse<Void> register(RegisterRequest request);
    APIResponse<Void> update(Long id, UpdateRequest request);
    Optional<Staff> findById(Long id);
    APIResponse<List<Staff>> findAll();
    APIResponse<Void> forgotPassword(ForgotPasswordRequest request);
}
