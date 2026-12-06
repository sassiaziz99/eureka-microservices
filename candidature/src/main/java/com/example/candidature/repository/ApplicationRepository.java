package com.example.candidature.repository;

import com.example.candidature.entity.Application;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ApplicationRepository extends JpaRepository<Application, Long> {
    // Pour la règle 4 : vérifier si une candidature existe déjà
    Optional<Application> findByCandidateIdAndJobId(Long candidateId, Long jobId);

    // Pour les filtres de l'API
    List<Application> findByCandidateId(Long candidateId);
    List<Application> findByJobId(Long jobId);
}