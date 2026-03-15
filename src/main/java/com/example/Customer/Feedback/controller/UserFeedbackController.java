package com.example.Customer.Feedback.controller;

import com.example.Customer.Feedback.dto.Response;
import com.example.Customer.Feedback.entity.Feedback;
import com.example.Customer.Feedback.service.FeedbackService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
@CrossOrigin("*")
public class UserFeedbackController {

    @Autowired
    FeedbackService feedbackService;

    @PostMapping("/{userId}")
    public ResponseEntity<Response> addFeedback(@RequestBody Feedback feedback,@PathVariable Long userId){
        return  new ResponseEntity<>(feedbackService.addFeedback(feedback,userId), HttpStatus.CREATED);
    }

    @GetMapping("/{userId}")
    public ResponseEntity<Response> getFeedback(@PathVariable Long userId){
        return  new ResponseEntity<>(feedbackService.getFeedbackById(userId),HttpStatus.OK);
    }

    @PutMapping("/{userId}")
    public ResponseEntity<Response> updateFeedback(@RequestBody Feedback feedback,@PathVariable Long userId){
        return  new ResponseEntity<>(feedbackService.editFeedback(feedback,userId),HttpStatus.OK);
    }
}
