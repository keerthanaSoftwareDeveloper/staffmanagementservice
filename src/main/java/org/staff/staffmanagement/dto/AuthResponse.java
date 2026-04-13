package org.staff.staffmanagement.dto;

import lombok.Data;

@Data
public class AuthResponse {
    private String token;
    private String message;
    private String profileImage;

    public AuthResponse(String token, String message) {
        this.token=token;
        this.message=message;
    }

    public AuthResponse(String token, String message, String profileImage) {
        this.token = token;
        this.message = message;
        this.profileImage = profileImage;
    }
}
