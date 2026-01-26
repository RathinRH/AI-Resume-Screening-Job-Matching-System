package com.resume.resumescreening.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.resume.resumescreening.entity.Job;

public interface JobRepository extends JpaRepository<Job, Long> {
}
