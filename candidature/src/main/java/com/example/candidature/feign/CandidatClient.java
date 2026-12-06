package com.example.candidature.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "CANDIDAT")
public interface CandidatClient {
    @GetMapping("/api/candidates/{id}")
    CandidateDto getCandidat(@PathVariable("id") Long id);
}