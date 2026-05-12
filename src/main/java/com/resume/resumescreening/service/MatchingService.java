package com.resume.resumescreening.service;

import java.util.*;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.resume.resumescreening.entity.Job;
import com.resume.resumescreening.entity.Resume;

@Service
public class MatchingService {

    // ─── Semantic expansion map ──────────────────────────────────────────────────
    private static final Map<String, Set<String>> SEMANTIC_MAP = new HashMap<>();

    // ─── Alias / fuzzy normalization ──────────────────────────────────────────────
    private static final Map<String, String> ALIASES = new HashMap<>();

    static {
        // Semantic expansions
        SEMANTIC_MAP.put("spring boot", Set.of("java", "spring", "backend"));
        SEMANTIC_MAP.put("react",       Set.of("javascript", "frontend", "web"));
        SEMANTIC_MAP.put("angular",     Set.of("javascript", "typescript", "frontend"));
        SEMANTIC_MAP.put("python",      Set.of("data science", "machine learning", "backend"));
        SEMANTIC_MAP.put("django",      Set.of("python", "backend"));
        SEMANTIC_MAP.put("scikit-learn",Set.of("python", "machine learning"));
        SEMANTIC_MAP.put("tensorflow",  Set.of("python", "deep learning", "ai"));
        SEMANTIC_MAP.put("pytorch",     Set.of("python", "deep learning", "ai"));
        SEMANTIC_MAP.put("selenium",    Set.of("testing", "automation", "quality assurance"));
        SEMANTIC_MAP.put("flutter",     Set.of("dart", "mobile", "ios", "android"));
        SEMANTIC_MAP.put("aws",         Set.of("cloud", "devops", "infrastructure"));
        SEMANTIC_MAP.put("docker",      Set.of("devops", "containers", "kubernetes"));
        SEMANTIC_MAP.put("firewall",    Set.of("security", "networking", "cyber security"));
        SEMANTIC_MAP.put("penetration testing", Set.of("security", "ethical hacking", "cyber security"));
        SEMANTIC_MAP.put("soc",         Set.of("security", "incident response", "cyber security"));
        SEMANTIC_MAP.put("excel",       Set.of("data analysis", "office", "reporting"));
        SEMANTIC_MAP.put("node.js",     Set.of("javascript", "backend", "web"));
        SEMANTIC_MAP.put("kubernetes",  Set.of("devops", "docker", "containers", "cloud"));
        SEMANTIC_MAP.put("kafka",       Set.of("messaging", "streaming", "backend"));

        // Fuzzy aliases
        ALIASES.put("reactjs", "react");
        ALIASES.put("react.js", "react");
        ALIASES.put("nodejs", "node.js");
        ALIASES.put("node", "node.js");
        ALIASES.put("expressjs", "express");
        ALIASES.put("vuejs", "vue");
        ALIASES.put("vue.js", "vue");
        ALIASES.put("angularjs", "angular");
        ALIASES.put("springboot", "spring boot");
        ALIASES.put("postgres", "postgresql");
        ALIASES.put("js", "javascript");
        ALIASES.put("ts", "typescript");
        ALIASES.put("k8s", "kubernetes");
        ALIASES.put("ml", "machine learning");
        ALIASES.put("dl", "deep learning");
        ALIASES.put("rest", "rest api");
        ALIASES.put("restful", "rest api");
        ALIASES.put("ci cd", "ci/cd");
        ALIASES.put("scss", "sass");
        ALIASES.put("tailwindcss", "tailwind");
    }

    // ─── Normalize a skill token ─────────────────────────────────────────────────
    private String normalize(String raw) {
        String s = raw.trim().toLowerCase();
        return ALIASES.getOrDefault(s, s);
    }

    // ─── Expand a skill set with aliases + semantics ─────────────────────────────
    private Set<String> expand(Set<String> skills) {
        Set<String> expanded = new HashSet<>(skills);
        for (String skill : skills) {
            if (SEMANTIC_MAP.containsKey(skill)) {
                expanded.addAll(SEMANTIC_MAP.get(skill));
            }
        }
        return expanded;
    }

    // ─── Parse comma-separated skills to a normalized set ────────────────────────
    private Set<String> parseSkills(String csv) {
        if (csv == null || csv.isBlank()) return Collections.emptySet();
        Set<String> result = new HashSet<>();
        for (String s : csv.split(",")) {
            String norm = normalize(s);
            if (!norm.isEmpty()) result.add(norm);
        }
        return result;
    }

    // ─── Core matching method ─────────────────────────────────────────────────────
    public Map<String, Object> matchResumeToJob(Resume resume, Job job) {

        // Resume skills (expanded)
        Set<String> resumeSkills = expand(parseSkills(resume.getSkills()));

        // Job must-have skills
        Set<String> mustHave = parseSkills(job.getMustHaveSkills());
        // Job nice-to-have skills
        Set<String> niceToHave = parseSkills(job.getNiceToHaveSkills());
        // Legacy fallback
        if (mustHave.isEmpty() && niceToHave.isEmpty()) {
            mustHave = parseSkills(job.getRequiredSkills());
        }

        // Matched / missing must-have
        Set<String> matchedMust = new HashSet<>(resumeSkills);
        matchedMust.retainAll(mustHave);
        Set<String> missingMust = new HashSet<>(mustHave);
        missingMust.removeAll(resumeSkills);

        // Matched / missing nice-to-have
        Set<String> matchedNice = new HashSet<>(resumeSkills);
        matchedNice.retainAll(niceToHave);
        Set<String> missingNice = new HashSet<>(niceToHave);
        missingNice.removeAll(resumeSkills);

        // Weighted score: must-have = 2 pts each, nice-to-have = 1 pt each
        double totalPoints = (mustHave.size() * 2.0) + (niceToHave.size() * 1.0);
        double earnedPoints = (matchedMust.size() * 2.0) + (matchedNice.size() * 1.0);

        // Fallback: if no weighted breakdown, straight percentage of all job skills
        double matchPercentage;
        if (totalPoints == 0) {
            matchPercentage = 0;
        } else {
            matchPercentage = (earnedPoints / totalPoints) * 100;
        }

        // Combined matched / missing for UI
        Set<String> allMatched = new HashSet<>(matchedMust);
        allMatched.addAll(matchedNice);
        Set<String> allMissing = new HashSet<>(missingMust);
        allMissing.addAll(missingNice);

        // Experience check
        boolean experienceMatch = job.getMinExperience() == null || resume.getExperience() >= job.getMinExperience();

        // Accept threshold (per-job or 60%)
        int threshold = job.getAcceptThreshold();
        String status = (matchPercentage >= threshold && experienceMatch) ? "ACCEPTED" : "REJECTED";

        // Response map
        Map<String, Object> response = new LinkedHashMap<>();
        response.put("jobTitle",         job.getTitle());
        response.put("jobId",            job.getId());
        response.put("matchedSkills",    allMatched);
        response.put("missingSkills",    allMissing);
        response.put("matchPercentage",  Math.round(matchPercentage * 10.0) / 10.0);
        response.put("experienceMatch",  experienceMatch);
        response.put("status",           status);
        response.put("threshold",        threshold);
        response.put("mustHaveMatched",  matchedMust);
        response.put("mustHaveMissing",  missingMust);
        response.put("niceToHaveMatched",matchedNice);
        response.put("niceToHaveMissing",missingNice);

        return response;
    }

    // ─── Rank against all jobs ─────────────────────────────────────────────────────
    public List<Map<String, Object>> rankAgainstAllJobs(Resume resume, List<Job> jobs) {
        return jobs.stream()
            .map(job -> matchResumeToJob(resume, job))
            .sorted((a, b) -> Double.compare(
                (Double) b.get("matchPercentage"),
                (Double) a.get("matchPercentage")))
            .collect(Collectors.toList());
    }
}
