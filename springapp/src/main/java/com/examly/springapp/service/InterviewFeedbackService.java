package com.examly.springapp.service;

import com.examly.springapp.model.InterviewFeedback;
import com.examly.springapp.repository.InterviewFeedbackRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InterviewFeedbackService {

    private final InterviewFeedbackRepository repository;

    public InterviewFeedbackService(InterviewFeedbackRepository repository) {
        this.repository = repository;
    }

    public InterviewFeedback create(InterviewFeedback interviewFeedback) {
        return repository.save(interviewFeedback);
    }

    public List<InterviewFeedback> getAll() {
        return repository.findAll();
    }

    public InterviewFeedback getById(long id) {
        return repository.findById(id).orElse(null);
    }
    
    public InterviewFeedback update(long id, InterviewFeedback interviewFeedback) {
        if (repository.existsById(id)) {
            InterviewFeedback existing = repository.findById(id).orElse(null);
            if (existing != null) {
                existing.setContent(interviewFeedback.getContent());
                existing.setIsInternal(interviewFeedback.getIsInternal());
                existing.setInterviewRound(interviewFeedback.getInterviewRound());
                return repository.save(existing);
            }
        }
        return null;
    }
    
    public void delete(long id) {
        repository.deleteById(id);
    }
    
    public List<InterviewFeedback> getByApplicationId(long applicationId) {
        return repository.findByJobApplicationApplicationId(applicationId);
    }
}
