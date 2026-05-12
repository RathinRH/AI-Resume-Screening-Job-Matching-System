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

            case "Frontend Developer":
                job.setTitle("Frontend Developer");
                job.setRequiredSkills("react,javascript,typescript,html,css");
                job.setMinExperience(2);
                break;

            case "Data Scientist":
                job.setTitle("Data Scientist");
                job.setRequiredSkills("python,sql,machine learning,scikit-learn");
                job.setMinExperience(3);
                break;

            case "DevOps Engineer":
                job.setTitle("DevOps Engineer");
                job.setRequiredSkills("aws,docker,kubernetes,jenkins,git");
                job.setMinExperience(3);
                break;

            case "Python Developer":
                job.setTitle("Python Developer");
                job.setRequiredSkills("python,django,rest api,sql");
                job.setMinExperience(2);
                break;

            case "QA Automation Engineer":
                job.setTitle("QA Automation Engineer");
                job.setRequiredSkills("selenium,testing,automation,java");
                job.setMinExperience(2);
                break;

            case "Mobile App Developer":
                job.setTitle("Mobile App Developer");
                job.setRequiredSkills("flutter,dart,firebase,mobile");
                job.setMinExperience(2);
                break;

            case "Cyber Security Analyst":
                job.setTitle("Cyber Security Analyst");
                job.setRequiredSkills("firewall,networking,penetration testing,ethical hacking,soc,security");
                job.setMinExperience(3);
                break;

            case "Data Analyst":
                job.setTitle("Data Analyst");
                job.setRequiredSkills("sql,excel,tableau,power bi,python");
                job.setMinExperience(2);
                break;

            case "AI/ML Engineer":
                job.setTitle("AI/ML Engineer");
                job.setRequiredSkills("python,machine learning,deep learning,tensorflow,pytorch");
                job.setMinExperience(3);
                break;

            default:
                throw new IllegalArgumentException("Invalid job role");
        }

        return job;
    }
}
