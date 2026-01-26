package com.resume.resumescreening.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.resume.resumescreening.entity.Resume;

public interface ResumeRepository extends JpaRepository<Resume, Long> {
}
