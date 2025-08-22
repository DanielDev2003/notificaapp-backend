package com.notificaapp.notificaapp_back.model.dto;

import com.notificaapp.notificaapp_back.model.enums.UserRole;

public record RegisterResponseDto(String email, String username, String city, UserRole role) {
}
