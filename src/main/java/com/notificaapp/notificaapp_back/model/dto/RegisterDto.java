package com.notificaapp.notificaapp_back.model.dto;

import com.notificaapp.notificaapp_back.model.enums.UserRole;

public record RegisterDto(String email, String password, String username, String city, UserRole role) {
}
