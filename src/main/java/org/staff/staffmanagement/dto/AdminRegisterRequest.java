package org.staff.staffmanagement.dto;

import lombok.Data;

@Data
public class AdminRegisterRequest {
    private String username;
    private String password;
    private String email;

}
