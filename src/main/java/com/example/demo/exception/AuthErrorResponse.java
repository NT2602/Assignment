package com.example.demo.exception;

public record AuthErrorResponse(
        String timestamp,
        int status,
        String error,
        String message,
        String path
) {}
