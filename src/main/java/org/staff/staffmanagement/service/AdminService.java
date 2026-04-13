package org.staff.staffmanagement.service;

import org.staff.staffmanagement.common.APIResponse;
import org.staff.staffmanagement.dto.AdminLoginRequest;
import org.staff.staffmanagement.dto.AdminRegisterRequest;
import org.staff.staffmanagement.dto.AuthResponse;
import org.staff.staffmanagement.dto.ForgotPasswordRequest;
import org.staff.staffmanagement.entity.Admin;

import java.util.Optional;

public interface AdminService {

    AuthResponse login(AdminLoginRequest request);
    APIResponse<Void> register(AdminRegisterRequest request);
    Optional<Admin> findById(Long id);

    APIResponse<Void> forgotPassword(ForgotPasswordRequest request);
}
