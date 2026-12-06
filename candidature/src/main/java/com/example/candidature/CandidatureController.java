package com.example.candidature;

import com.example.candidature.entity.Application;
import com.example.candidature.service.ApplicationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/mic3/candidature")
public class CandidatureController {

    @Autowired
    private ApplicationService applicationService;

    // Créer une candidature
    @PostMapping("/applications")
    public ResponseEntity<?> createApplication(@RequestParam Long candidateId,
                                               @RequestParam Long jobId,
                                               @RequestParam String motivation,
                                               @RequestParam(required = false) LocalDate applicationDate) {
        try {
            Application application = applicationService.createApplication(candidateId, jobId, motivation, applicationDate);
            return ResponseEntity.status(HttpStatus.CREATED).body(application);
        } catch (RuntimeException e) {
            String message = e.getMessage();

            // Service indisponible (503)
            if (message.contains("Service Candidat indisponible") || message.contains("Service Job indisponible")) {
                return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).body(Map.of("error", message));
            }

            // Candidat ou Job introuvable (404)
            if (message.contains("Candidat introuvable") || message.contains("Job introuvable")) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", message));
            }

            // Job non disponible (409)
            if (message.contains("job n'est plus disponible")) {
                return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("error", message));
            }

            // Déjà postulé (409)
            if (message.contains("déjà postulé")) {
                return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("error", message));
            }

            // Date dans le futur (400)
            if (message.contains("date ne peut pas être dans le futur")) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("error", message));
            }

            // Erreur inattendue (500)
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of("error", message));
        }
    }

    // Lister les candidatures
    @GetMapping("/applications")
    public List<Application> getApplications(@RequestParam(required = false) Long candidateId,
                                             @RequestParam(required = false) Long jobId) {
        if (candidateId != null) {
            return applicationService.findByCandidateId(candidateId);
        }
        if (jobId != null) {
            return applicationService.findByJobId(jobId);
        }
        return applicationService.findAll();
    }
}