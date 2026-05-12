package com.resume.resumescreening.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "JOBS")
public class Job {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    // Comma-separated critical skills (count double in scoring)
    @Column(length = 2000)
    private String mustHaveSkills;

    // Comma-separated nice-to-have skills (count single)
    @Column(length = 2000)
    private String niceToHaveSkills;

    // Legacy field kept for backward compatibility
    @Column(length = 2000)
    private String requiredSkills;

    private Integer minExperience;

    // Accept threshold (default 60%)
    private Integer acceptThreshold = 60;

    private String description;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getMustHaveSkills() { return mustHaveSkills; }
    public void setMustHaveSkills(String mustHaveSkills) { this.mustHaveSkills = mustHaveSkills; }

    public String getNiceToHaveSkills() { return niceToHaveSkills; }
    public void setNiceToHaveSkills(String niceToHaveSkills) { this.niceToHaveSkills = niceToHaveSkills; }

    public String getRequiredSkills() {
        // Return combined or legacy
        if (mustHaveSkills != null && !mustHaveSkills.isBlank()) {
            String combined = mustHaveSkills;
            if (niceToHaveSkills != null && !niceToHaveSkills.isBlank()) {
                combined += "," + niceToHaveSkills;
            }
            return combined;
        }
        return requiredSkills != null ? requiredSkills : "";
    }
    public void setRequiredSkills(String requiredSkills) { this.requiredSkills = requiredSkills; }

    public Integer getMinExperience() { return minExperience; }
    public void setMinExperience(Integer minExperience) { this.minExperience = minExperience; }

    public Integer getAcceptThreshold() { return acceptThreshold != null ? acceptThreshold : 60; }
    public void setAcceptThreshold(Integer acceptThreshold) { this.acceptThreshold = acceptThreshold; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
