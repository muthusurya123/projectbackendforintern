package com.examly.springapp.service;

import com.examly.springapp.model.JobApplication;
import com.examly.springapp.repository.JobApplicationRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobApplicationServiceImpl {

    private final JobApplicationRepository repository;

    public JobApplicationServiceImpl(JobApplicationRepository repository) {
        this.repository = repository;
    }

    public JobApplication create(JobApplication jobApplication) {
        return repository.save(jobApplication);
    }

    public List<JobApplication> getAll() {
        return repository.findAll();
    }

    public JobApplication getById(long id) {
        return repository.findById(id).orElse(null);
    }
    
    public JobApplication update(long id, JobApplication jobApplication) {
        if (repository.existsById(id)) {
            jobApplication.setApplicationId(id);
            return repository.save(jobApplication);
        }
        return null;
    }
    
    public void delete(long id) {
        repository.deleteById(id);
    }
}