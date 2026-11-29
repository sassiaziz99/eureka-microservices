package com.example.candidat;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/candidates")
public class CandidatController {

    @GetMapping("/hello")
    public String hello() {
        return "Hello from Candidat Service!";
    }

    @GetMapping("/health")
    public String health() {
        return "OK";
    }

    // LA NOUVELLE METHODE EST ICI, DANS LA CLASSE
    @GetMapping("/{id}")
    public String getCandidat(@PathVariable String id) {
        return "Candidat trouvé avec l'ID : " + id;
    }

}