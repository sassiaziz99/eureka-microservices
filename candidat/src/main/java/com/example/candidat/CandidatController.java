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
    public org.springframework.http.ResponseEntity<java.util.Map<String, Object>> getCandidat(@PathVariable Long id) {

        // On simule une base de données : seuls les IDs 1 et 2 existent
        if (id != 1L && id != 2L) {
            // Si l'ID n'existe pas, on renvoie une 404
            return org.springframework.http.ResponseEntity.notFound().build();
        }

        // Sinon, on renvoie le candidat
        java.util.Map<String, Object> candidat = new java.util.HashMap<>();
        candidat.put("id", id);
        candidat.put("firstname", "Badia");
        candidat.put("lastname", "Abouhdid");
        candidat.put("email", "badia@example.com");

        java.util.Map<String, Object> address = new java.util.HashMap<>();
        address.put("id", 1L);
        address.put("street", "Avenue Habib Bourguiba");
        address.put("houseNumber", "12B");
        address.put("zipCode", "1001");
        address.put("candidateId", id);

        candidat.put("address", address);

        return org.springframework.http.ResponseEntity.ok(candidat);
    }
}