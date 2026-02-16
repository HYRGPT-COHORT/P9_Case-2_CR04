package com.its.user.dto;

public record LoginRequestDTO(
        String email,
        String password,
        String role
) {}