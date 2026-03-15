package com.example.Customer.Feedback.controller;

import com.example.Customer.Feedback.dto.Response;
import com.example.Customer.Feedback.entity.Feedback;
import com.example.Customer.Feedback.service.AdminFeedbackService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin")
@CrossOrigin("*")
public class AdminFeedbackController {

    @Autowired
    AdminFeedbackService adminFeedbackService;

    @GetMapping("/{userId}")
    public ResponseEntity<Response> viewAllFeedback(@PathVariable Long userId){
        return  new ResponseEntity<>(adminFeedbackService.viewAllFeedback(userId), HttpStatus.OK);
    }

    @DeleteMapping("/{userId}/{feedbackId}")
    public ResponseEntity<Response> deleteFeedback(@PathVariable Long feedbackId,@PathVariable Long userId){
        return new ResponseEntity<>(adminFeedbackService.deleteFeedback(feedbackId,userId),HttpStatus.OK);
    }

    @PutMapping("/{userId}")
    public ResponseEntity<Response> updateFeedback(@RequestBody Feedback feedback,@PathVariable Long userId){
        return  new ResponseEntity<>(adminFeedbackService.editFeedback(feedback,userId),HttpStatus.OK);
    }


}
