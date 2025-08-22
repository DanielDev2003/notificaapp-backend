package com.notificaapp.notificaapp_back.model.dto;

import com.notificaapp.notificaapp_back.model.enums.UserRole;

public record LoginResponseDto(String token, UserLoginDto user) {
}
