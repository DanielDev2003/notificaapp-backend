package com.notificaapp.notificaapp_back.model.dto;

import com.notificaapp.notificaapp_back.model.enums.UserRole;

public record UserLoginDto(Long id, String username, String email, String city, UserRole role) {
}
