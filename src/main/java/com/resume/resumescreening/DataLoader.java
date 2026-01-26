package com.resume.resumescreening;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.resume.resumescreening.entity.Job;
import com.resume.resumescreening.entity.Resume;
import com.resume.resumescreening.repository.JobRepository;
import com.resume.resumescreening.repository.ResumeRepository;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner loadDemoData(
            ResumeRepository resumeRepository,
            JobRepository jobRepository) {

        return args -> {

            // ================= RESUMES =================

            // Resume 1: Rishab Sharma (MERN + QA)
            Resume r1 = new Resume();
            r1.setName("Rishab Sharma");
            r1.setSkills(
                    "html,css,javascript,react," +
                    "node,express,mongodb,mysql," +
                    "java,git,github,postman"
            );
            r1.setExperience(1); // Intern / Fresher level
            resumeRepository.save(r1);

            // Resume 2: Rathindra Halder (Frontend + Java)
            Resume r2 = new Resume();
            r2.setName("Rathindra Halder");
            r2.setSkills(
                    "html,css,javascript,react,tailwind," +
                    "java,spring,mysql,python,git,github"
            );
            r2.setExperience(1); // Student / Intern
            resumeRepository.save(r2);

            // ================= JOBS =================

            // Java Developer Job
            Job j1 = new Job();
            j1.setTitle("Java Developer");
            j1.setRequiredSkills("java,spring,hibernate,sql");
            j1.setMinExperience(1);
            jobRepository.save(j1);

            // Python Developer Job
            Job j2 = new Job();
            j2.setTitle("Python Developer");
            j2.setRequiredSkills("python,django,sql");
            j2.setMinExperience(1);
            jobRepository.save(j2);

            // Frontend Developer Job
            Job j3 = new Job();
            j3.setTitle("Frontend Developer");
            j3.setRequiredSkills("html,css,javascript,react");
            j3.setMinExperience(0);
            jobRepository.save(j3);

            // MERN Stack Developer Job
            Job j4 = new Job();
            j4.setTitle("MERN Stack Developer");
            j4.setRequiredSkills("mongodb,express,react,node");
            j4.setMinExperience(1);
            jobRepository.save(j4);

            System.out.println("✅ Realistic resume & job demo data loaded");
        };
    }
}
