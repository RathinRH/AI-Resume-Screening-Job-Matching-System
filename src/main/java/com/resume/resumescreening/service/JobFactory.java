package com.resume.resumescreening.service;

import com.resume.resumescreening.entity.Job;

public class JobFactory {

    public static Job getJobByRole(String role) {

        Job job = new Job();

        switch (role) {

            case "Java Developer":
                job.setTitle("Java Developer");
                job.setRequiredSkills("java,spring,hibernate,sql");
                job.setMinExperience(2);
                break;

            case "Backend Engineer":
                job.setTitle("Backend Engineer");
                job.setRequiredSkills("java,spring,rest,oracle");
                job.setMinExperience(3);
                break;

            case "Full Stack Developer":
                job.setTitle("Full Stack Developer");
                job.setRequiredSkills("java,spring,react,sql");
                job.setMinExperience(2);
                break;

            default:
                throw new IllegalArgumentException("Invalid job role");
        }

        return job;
    }
}
