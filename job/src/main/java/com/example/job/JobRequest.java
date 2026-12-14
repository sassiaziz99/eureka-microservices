package com.example.job;

public record JobRequest(
        String name,
        String description,
        boolean available,
        String date
) {}