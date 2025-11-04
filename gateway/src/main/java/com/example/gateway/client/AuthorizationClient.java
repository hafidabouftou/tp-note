package com.example.gateway.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "AUTHORIZATION-SERVICE")
public interface AuthorizationClient {

    @GetMapping("/api/v1/auth/authorize")
    Boolean authorize(
            @RequestParam("username") String username,
            @RequestParam("password") String password,
            @RequestParam("role") String role,
            @RequestParam("method") String method,
            @RequestParam("path") String path
    );
}