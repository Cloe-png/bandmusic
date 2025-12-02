package com.example.demo.api.model;

public record CreateMusicianRequest(
        String firstName,
        String lastName,
        String email,
        Integer age
) {}
