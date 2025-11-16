package com.lapzone.lapzone.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserDto {
    private Long id;
    private String email;
    private String name;
    private String phone;
    private String address; // Full address string
    private String role;
    private Boolean emailVerified;
    private String avatarUrl;
    private LocalDateTime createdAt;
}


