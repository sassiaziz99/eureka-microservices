package com.example.candidature.service;

import com.example.candidature.entity.Application;
import com.example.candidature.feign.CandidatClient;
import com.example.candidature.feign.JobClient;
import com.example.candidature.feign.JobDto;
import com.example.candidature.repository.ApplicationRepository;
import feign.FeignException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class ApplicationService {

    @Autowired
    private ApplicationRepository applicationRepository;

    @Autowired
    private CandidatClient candidatClient;

    @Autowired
    private JobClient jobClient;

    public Application createApplication(Long candidateId, Long jobId, String motivation, LocalDate applicationDate) {

// Règle 1 : Le candidat doit exister
        try {
            candidatClient.getCandidat(candidateId);
        } catch (FeignException.NotFound e) {
            throw new RuntimeException("Candidat introuvable");
        } catch (Exception e) {
            // Si le service est arrêté ou injoignable
            throw new RuntimeException("Service Candidat indisponible");
        }

// Règle 2 : Le job doit exister
        JobDto job;
        try {
            job = jobClient.getJob(jobId);
        } catch (FeignException.NotFound e) {
            throw new RuntimeException("Job introuvable");
        } catch (Exception e) {
            throw new RuntimeException("Service Job indisponible");
        }

        // Règle 3 : Le job doit être disponible
        if (!job.available()) {
            throw new RuntimeException("Le job n'est plus disponible");
        }

        // Règle 4 : Un candidat ne peut postuler qu'une seule fois
        if (applicationRepository.findByCandidateIdAndJobId(candidateId, jobId).isPresent()) {
            throw new RuntimeException("Vous avez déjà postulé à ce job");
        }

        // Règle 5 : La date ne peut pas être dans le futur
        LocalDate date = (applicationDate != null) ? applicationDate : LocalDate.now();
        if (date.isAfter(LocalDate.now())) {
            throw new RuntimeException("La date ne peut pas être dans le futur");
        }

        // Tout est bon, on sauvegarde
        Application application = new Application(candidateId, jobId, motivation, date);
        return applicationRepository.save(application);
    }

    public List<Application> findAll() {
        return applicationRepository.findAll();
    }

    public List<Application> findByCandidateId(Long candidateId) {
        return applicationRepository.findByCandidateId(candidateId);
    }

    public List<Application> findByJobId(Long jobId) {
        return applicationRepository.findByJobId(jobId);
    }
}