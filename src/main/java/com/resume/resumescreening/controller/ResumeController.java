package com.resume.resumescreening.controller;

import com.resume.resumescreening.entity.Resume;
import com.resume.resumescreening.repository.ResumeRepository;
import com.resume.resumescreening.service.ResumeParsingService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.*;

@RestController
@RequestMapping("/resumes")
@CrossOrigin("*")
public class ResumeController {

    private final ResumeRepository resumeRepository;
    private final ResumeParsingService resumeParsingService;

    public ResumeController(ResumeRepository resumeRepository, ResumeParsingService resumeParsingService) {
        this.resumeRepository = resumeRepository;
        this.resumeParsingService = resumeParsingService;
    }

    @PostMapping
    public Resume createResume(@RequestBody Resume resume) {
        return resumeRepository.save(resume);
    }

    // ─── Single resume upload ─────────────────────────────────────────────────────
    @PostMapping("/upload")
    public Map<String, Object> uploadResume(@RequestParam("file") MultipartFile file) throws IOException {
        String content = resumeParsingService.parseFile(file);
        String skills       = resumeParsingService.extractSkills(content);
        int experience      = resumeParsingService.extractExperience(content);
        String candidateName= resumeParsingService.extractCandidateName(content);
        String email        = resumeParsingService.extractEmail(content);
        String phone        = resumeParsingService.extractPhone(content);
        String education    = resumeParsingService.extractEducation(content);

        Resume resume = new Resume();
        resume.setName(candidateName != null ? candidateName : file.getOriginalFilename());
        resume.setCandidateName(candidateName);
        resume.setEmail(email);
        resume.setPhone(phone);
        resume.setEducation(education);
        resume.setSkills(skills);
        resume.setExperience(experience);

        resumeRepository.save(resume);

        Map<String, Object> response = new LinkedHashMap<>();
        response.put("id",            resume.getId());
        response.put("skills",        skills);
        response.put("experience",    experience);
        response.put("candidateName", candidateName);
        response.put("email",         email);
        response.put("phone",         phone);
        response.put("education",     education);
        return response;
    }

    // ─── Bulk upload (multiple resumes for one job) ───────────────────────────────
    @PostMapping("/bulk-upload")
    public List<Map<String, Object>> bulkUpload(@RequestParam("files") List<MultipartFile> files) throws IOException {
        List<Map<String, Object>> results = new ArrayList<>();
        for (MultipartFile file : files) {
            try {
                Map<String, Object> parsed = uploadResume(file);
                parsed.put("fileName", file.getOriginalFilename());
                results.add(parsed);
            } catch (Exception e) {
                Map<String, Object> err = new LinkedHashMap<>();
                err.put("fileName", file.getOriginalFilename());
                err.put("error", e.getMessage());
                results.add(err);
            }
        }
        return results;
    }

    @GetMapping
    public List<Resume> getAllResumes() {
        return resumeRepository.findAll();
    }
}
