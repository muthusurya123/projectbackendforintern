package com.examly.springapp.service;

import com.examly.springapp.model.JobPosition;
import com.examly.springapp.repository.JobPositionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobPositionServiceImpl {

    private final JobPositionRepository repository;

    public JobPositionServiceImpl(JobPositionRepository repository) {
        this.repository = repository;
    }

    public List<JobPosition> getAll() {
        return repository.findAll();
    }

    public JobPosition getById(long id) {
        return repository.findById(id).orElse(null);
    }
    
    public JobPosition create(JobPosition jobPosition) {
        return repository.save(jobPosition);
    }
    
    public JobPosition update(long id, JobPosition jobPosition) {
        if (repository.existsById(id)) {
            jobPosition.setPositionId(id);
            return repository.save(jobPosition);
        }
        return null;
    }
    
    public void delete(long id) {
        repository.deleteById(id);
    }
    
    public List<JobPosition> searchByKeyword(String keyword) {
        return repository.findByKeyword(keyword);
    }
}