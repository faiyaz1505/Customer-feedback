package com.example.Customer.Feedback.service;

import com.example.Customer.Feedback.dto.Response;
import com.example.Customer.Feedback.entity.Feedback;
import com.example.Customer.Feedback.entity.User;
import com.example.Customer.Feedback.repo.FeedbackRepo;
import com.example.Customer.Feedback.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.ResourceBundle;

@Service
public class AdminFeedbackService {

    @Autowired
    FeedbackRepo feedbackRepo;

    @Autowired
    UserRepo userRepo;

    public Response viewAllFeedback(Long userId){
        Response response=new Response();
        User user=userRepo.findById(userId).orElseThrow(()->new RuntimeException("Incorrect UserId"));
        if(!user.getRole().equalsIgnoreCase("Admin")){
            throw new RuntimeException("You are not authorized to see all feedback");
        }
         else {
            List<Feedback> feedbackList=feedbackRepo.findAll();
            response.setStatusMsg("Feedback fetched successfully");
            response.setPayload(feedbackList);
            response.setStatus("Success");
        }
         return response;
    }

    public Response deleteFeedback(Long feedbackId,Long userId){
        Response response=new Response();
        User user=userRepo.findById(userId).orElseThrow(()->new RuntimeException("Incorrect UserId"));
        if(!user.getRole().equalsIgnoreCase("Admin")){
            throw new RuntimeException("You are not authorized to delete feedback");
        }else{
            feedbackRepo.deleteById(feedbackId);
            response.setStatusMsg("Feedback deleted successfully");
            response.setPayload("feedbackId- "+feedbackId);
            response.setStatus("Success");
        }
        return response;
    }

    public Response editFeedback(Feedback feedback,Long userId){
        Response response=new Response();
        User user=userRepo.findById(userId).orElseThrow(()->new RuntimeException("Incorrect UserId"));
        if(!user.getRole().equalsIgnoreCase("Admin")){
            throw new RuntimeException("You are not authorized to update feedback");
        }else {
            Feedback feedback1=feedbackRepo.findById(feedback.getFeedbackId()).orElseThrow(()->new RuntimeException("This feedback is not available or incorrect feedbackId"));
            feedback1.setFeedbackMsg(feedback.getFeedbackMsg());
            feedbackRepo.save(feedback1);
            response.setStatus("Success");
            response.setPayload(feedback1);
            response.setStatusMsg("Feedback updated successfully");
        }
        return response;
    }
}
