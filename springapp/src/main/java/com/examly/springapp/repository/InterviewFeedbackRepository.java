package com.examly.springapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.examly.springapp.model.InterviewFeedback;
import java.util.List;

@Repository
public interface InterviewFeedbackRepository extends JpaRepository<InterviewFeedback,Long> {
    
    @Query("SELECT f FROM InterviewFeedback f WHERE f.jobApplication.applicationId = :applicationId")
    List<InterviewFeedback> findByJobApplicationApplicationId(@Param("applicationId") Long applicationId);
}
