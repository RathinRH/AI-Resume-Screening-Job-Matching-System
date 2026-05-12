package com.resume.resumescreening.controller;

import com.resume.resumescreening.entity.Job;
import com.resume.resumescreening.repository.JobRepository;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/jobs")
@CrossOrigin("*")
public class JobController {

    private final JobRepository jobRepository;

    public JobController(JobRepository jobRepository) {
        this.jobRepository = jobRepository;
    }

    @GetMapping
    public List<Job> getAllJobs() {
        return jobRepository.findAll(Sort.by(Sort.Direction.ASC, "title"));
    }

    @PostMapping
    public Job createJob(@RequestBody Job job) {
        return jobRepository.save(job);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Job> updateJob(@PathVariable Long id, @RequestBody Job updated) {
        Optional<Job> existing = jobRepository.findById(id);
        if (existing.isEmpty()) return ResponseEntity.notFound().build();
        Job job = existing.get();
        job.setTitle(updated.getTitle());
        job.setMustHaveSkills(updated.getMustHaveSkills());
        job.setNiceToHaveSkills(updated.getNiceToHaveSkills());
        job.setRequiredSkills(updated.getRequiredSkills());
        job.setMinExperience(updated.getMinExperience());
        job.setAcceptThreshold(updated.getAcceptThreshold());
        job.setDescription(updated.getDescription());
        return ResponseEntity.ok(jobRepository.save(job));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteJob(@PathVariable Long id) {
        if (!jobRepository.existsById(id)) return ResponseEntity.notFound().build();
        jobRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
