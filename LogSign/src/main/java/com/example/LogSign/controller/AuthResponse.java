package com.example.LogSign.controller;

public record AuthResponse(
        String token,
        String role
) {}
