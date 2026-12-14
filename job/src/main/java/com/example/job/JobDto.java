package com.example.job;

import java.time.LocalDate;

public record JobDto(
        Long id,
        String name,
        String description,
        boolean available,
        String date // <-- String au lieu de LocalDate
) {}