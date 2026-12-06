package com.example.candidature.feign;

public record CandidateDto(
        Long id,
        String firstname,
        String lastname,
        String email,
        AddressDto address
) {}

record AddressDto(
        Long id,
        String street,
        String houseNumber,
        String zipCode,
        Long candidateId
) {}