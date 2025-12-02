package com.example.demo.api.model;

public class MusicianNotFoundException extends RuntimeException {
    public MusicianNotFoundException(String message) {
        super(message);
    }
}
