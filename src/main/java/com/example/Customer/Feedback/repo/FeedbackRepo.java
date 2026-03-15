package com.example.Customer.Feedback.repo;

import com.example.Customer.Feedback.dto.Response;
import com.example.Customer.Feedback.entity.Feedback;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FeedbackRepo extends JpaRepository<Feedback,Long> {

    Feedback findByUserId(String userId);
}
