package com.resume.resumescreening.service;

import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

import org.springframework.stereotype.Service;

import com.resume.resumescreening.entity.Job;
import com.resume.resumescreening.entity.Resume;

@Service
public class MatchingService {

    public Map<String, Object> matchResumeToJob(Resume resume, Job job) {

        // Convert resume skills to set
        Set<String> resumeSkills = new HashSet<>();
        for (String s : resume.getSkills().split(",")) {
            resumeSkills.add(s.trim().toLowerCase());
        }

        // Convert job skills to set
        Set<String> jobSkills = new HashSet<>();
        for (String s : job.getRequiredSkills().split(",")) {
            jobSkills.add(s.trim().toLowerCase());
        }

        // Find matched skills
        Set<String> matchedSkills = new HashSet<>(resumeSkills);
        matchedSkills.retainAll(jobSkills);

        // Find missing skills
        Set<String> missingSkills = new HashSet<>(jobSkills);
        missingSkills.removeAll(resumeSkills);

        // Calculate match percentage
        double matchPercentage =
                ((double) matchedSkills.size() / jobSkills.size()) * 100;

        // Experience check
        boolean experienceMatch =
                resume.getExperience() >= job.getMinExperience();

        // Final status
        String status =
        (matchPercentage >= 60 && experienceMatch)
        ? "ACCEPTED"
        : "REJECTED";


        // Response
        Map<String, Object> response = new LinkedHashMap<>();
        response.put("jobTitle", job.getTitle());
        response.put("matchedSkills", matchedSkills);
        response.put("missingSkills", missingSkills);
        //response.put("matchPercentage", matchPercentage);
        response.put("experienceMatch", experienceMatch);
        response.put("status", status);

        return response;
    }
}
