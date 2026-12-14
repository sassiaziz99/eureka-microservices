package com.example.job;

import com.example.job.JobProducer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/api/jobs")
public class JobController {

    @Autowired
    private JobProducer jobProducer;

    private final AtomicLong counter = new AtomicLong(1);

    @GetMapping("/hello")
    public String hello() {
        return "Hello from Job Service!";
    }

    @GetMapping("/{id}")
    public JobDto getJob(@PathVariable Long id) {
        boolean isAvailable = (id != 2L);
        return new JobDto(id, "Développeur Java", "Offre de test", isAvailable, "2026-12-06");
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public JobDto createJob(@RequestBody JobRequest request) {
        Long id = counter.getAndIncrement();
        JobDto savedJob = new JobDto(
                id,
                request.name(),
                request.description(),
                request.available(),
                request.date()
        );

        // Envoi du message à RabbitMQ
        String message = "Nouvelle offre disponible : " + savedJob.name();
        jobProducer.envoyerNotification(message);

        return savedJob;
    }
}