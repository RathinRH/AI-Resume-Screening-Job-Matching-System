package com.resume.resumescreening.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "RESUMES")
public class Resume {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    // Auto-extracted candidate info
    private String candidateName;
    private String email;
    private String phone;
    private String education;

    @Column(length = 4000)
    private String skills;

    private int experience; // years

    public Resume() {}

    public Resume(String name, String skills, int experience) {
        this.name = name;
        this.skills = skills;
        this.experience = experience;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCandidateName() { return candidateName; }
    public void setCandidateName(String candidateName) { this.candidateName = candidateName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getEducation() { return education; }
    public void setEducation(String education) { this.education = education; }

    public String getSkills() { return skills; }
    public void setSkills(String skills) { this.skills = skills; }

    public int getExperience() { return experience; }
    public void setExperience(int experience) { this.experience = experience; }
}
