package com.resume.resumescreening.controller;

import com.resume.resumescreening.entity.Job;
import com.resume.resumescreening.entity.MatchingLog;
import com.resume.resumescreening.entity.Resume;
import com.resume.resumescreening.repository.JobRepository;
import com.resume.resumescreening.repository.MatchingLogRepository;
import com.resume.resumescreening.service.MatchingService;

import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@CrossOrigin("*")
public class ManualMatchController {

    private final MatchingService matchingService;
    private final JobRepository jobRepository;
    private final MatchingLogRepository matchingLogRepository;

    public ManualMatchController(MatchingService matchingService,
                                 JobRepository jobRepository,
                                 MatchingLogRepository matchingLogRepository) {
        this.matchingService = matchingService;
        this.jobRepository = jobRepository;
        this.matchingLogRepository = matchingLogRepository;
    }

    // ─── Single job match (by role title) ────────────────────────────────────────
    @PostMapping("/match/manual")
    public Map<String, Object> match(@RequestBody Map<String, Object> request) {
        Resume resume = buildResume(request);
        String role = (String) request.get("jobRole");

        // Try DB first, fall back to JobFactory
        Job job = jobRepository.findAll().stream()
            .filter(j -> j.getTitle().equalsIgnoreCase(role))
            .findFirst()
            .orElseGet(() -> com.resume.resumescreening.service.JobFactory.getJobByRole(role));

        Map<String, Object> result = matchingService.matchResumeToJob(resume, job);

        // Persist to history
        saveLog(resume, result);
        return result;
    }

    // ─── Rank against ALL jobs in DB ─────────────────────────────────────────────
    @PostMapping("/match/rank-all")
    public List<Map<String, Object>> rankAll(@RequestBody Map<String, Object> request) {
        Resume resume = buildResume(request);
        List<Job> allJobs = jobRepository.findAll();
        List<Map<String, Object>> ranked = matchingService.rankAgainstAllJobs(resume, allJobs);

        // Persist top result to history
        if (!ranked.isEmpty()) {
            saveLog(resume, ranked.get(0));
        }
        return ranked;
    }

    // ─── Helpers ─────────────────────────────────────────────────────────────────
    private Resume buildResume(Map<String, Object> request) {
        Resume resume = new Resume();
        resume.setName(Optional.ofNullable((String) request.get("candidateName")).orElse("Candidate"));
        resume.setCandidateName((String) request.get("candidateName"));
        resume.setSkills((String) request.get("resumeSkills"));
        resume.setExperience(((Number) request.get("experience")).intValue());
        return resume;
    }

    private void saveLog(Resume resume, Map<String, Object> result) {
        try {
            MatchingLog log = new MatchingLog();
            log.setCandidateName(resume.getName());
            log.setJobTitle((String) result.get("jobTitle"));
            log.setMatchPercentage(((Number) result.get("matchPercentage")).doubleValue());
            log.setExperienceMatch((Boolean) result.get("experienceMatch"));
            log.setStatus((String) result.get("status"));
            @SuppressWarnings("unchecked")
            Set<String> matched = (Set<String>) result.get("matchedSkills");
            @SuppressWarnings("unchecked")
            Set<String> missing = (Set<String>) result.get("missingSkills");
            log.setMatchedSkills(matched != null ? String.join(", ", matched) : "");
            log.setMissingSkills(missing != null ? String.join(", ", missing) : "");
            matchingLogRepository.save(log);
        } catch (Exception ignored) {}
    }
}
