package com.resume.resumescreening.controller;

import java.util.Map;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.resume.resumescreening.entity.Job;
import com.resume.resumescreening.entity.Resume;
import com.resume.resumescreening.service.JobFactory;
import com.resume.resumescreening.service.MatchingService;

@RestController
@CrossOrigin
public class ManualMatchController {

    private final MatchingService matchingService;

    public ManualMatchController(MatchingService matchingService) {
        this.matchingService = matchingService;
    }

    @PostMapping("/match/manual")
    public Map<String, Object> match(@RequestBody Map<String, Object> request) {

        // Resume
        Resume resume = new Resume();
        resume.setName("Candidate");
        resume.setSkills((String) request.get("resumeSkills"));
        resume.setExperience(((Number) request.get("experience")).intValue());

        // Job (based on role selected in UI)
        String role = (String) request.get("jobRole");
        Job job = JobFactory.getJobByRole(role);

        return matchingService.matchResumeToJob(resume, job);
    }
}
