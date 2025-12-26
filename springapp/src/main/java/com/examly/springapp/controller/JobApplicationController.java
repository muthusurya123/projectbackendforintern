package com.examly.springapp.controller;

import com.examly.springapp.model.JobApplication;
import com.examly.springapp.service.JobApplicationService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/job-applications")
public class JobApplicationController {

    private final JobApplicationService service;

    public JobApplicationController(JobApplicationService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<JobApplication> createJobApplication(
            @RequestBody(required = false) JobApplication jobApplication) {

        if (jobApplication == null) {
            return ResponseEntity.badRequest().build();
        }
        JobApplication saved = service.create(jobApplication);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<JobApplication>> getAllJobApplications() {
        List<JobApplication> list = service.getAll();
        if (list.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<String> getJobApplicationById(@PathVariable long id) {
        JobApplication jobApplication = service.getById(id);
        if (jobApplication == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Job application not found");
        }
        return ResponseEntity.ok("Job application found");
    }

    @PutMapping("/{id}")
    public ResponseEntity<JobApplication> updateJobApplication(@PathVariable long id, @RequestBody JobApplication jobApplication) {
        JobApplication updated = service.update(id, jobApplication);
        if (updated == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteJobApplication(@PathVariable long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
