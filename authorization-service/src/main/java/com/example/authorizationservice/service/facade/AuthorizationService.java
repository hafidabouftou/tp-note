package com.example.authorizationservice.service.facade;

import com.example.authorizationservice.controller.dto.response.AuthResponseDto;

public interface AuthorizationService {
    AuthResponseDto authenticate(String username, String password, String role);
}