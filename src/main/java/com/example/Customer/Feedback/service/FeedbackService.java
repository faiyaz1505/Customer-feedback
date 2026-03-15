package com.example.Customer.Feedback.service;


import com.example.Customer.Feedback.dto.Response;
import com.example.Customer.Feedback.entity.Feedback;
import com.example.Customer.Feedback.entity.User;
import com.example.Customer.Feedback.repo.FeedbackRepo;
import com.example.Customer.Feedback.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@Service
public class FeedbackService {

    @Autowired
    FeedbackRepo feedbackRepo;

    @Autowired
    UserRepo userRepo;

    public Response addFeedback(Feedback feedback,Long userId){
        User user=userRepo.findById(userId).orElseThrow(()->new RuntimeException("Invalid User Id"));
        String role=user.getRole();
        Response response=new Response();
        LocalDate today = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd");
        String formattedDate = today.format(formatter);
        feedback.setFeedbackDate(formattedDate);
        feedback.setUserId(userId.toString());
        if(role.equals("User")){
            response.setStatus("Success");
            response.setStatusMsg("Feedback saved successfully");
            response.setPayload(feedbackRepo.save(feedback));

        }else {
            throw new RuntimeException("Only user is allowed to save feedback");
        }
        return response;
    }

    public Response getFeedbackById(Long userId){
        Response response=new Response();
        Feedback feedback=feedbackRepo.findByUserId(userId.toString());
        if(feedback==null){
            throw new RuntimeException("You have not submitted any feedback");
        }else {
            response.setPayload(feedback);
            response.setStatus("Success");
            response.setStatusMsg("Feedback fetched Successfully");
        }
        return  response;
    }


    public Response editFeedback(Feedback feedback,Long userId){
        System.out.println(feedback);
        Response response=new Response();
        User user=userRepo.findById(userId).orElseThrow(()->new RuntimeException("Incorrect UserId"));
            Feedback feedback1=feedbackRepo.findById(feedback.getFeedbackId()).orElseThrow(()->new RuntimeException("This feedback is not available or incorrect feedbackId"));
            feedback1.setFeedbackMsg(feedback.getFeedbackMsg());
        System.out.println(feedback1);
            feedbackRepo.save(feedback1);
            response.setStatus("Success");
            response.setPayload(feedback1);
            response.setStatusMsg("Feedback updated successfully");

        return response;
    }
}
