package com.example.Customer.Feedback.service;

import com.example.Customer.Feedback.dto.Response;
import com.example.Customer.Feedback.entity.User;
import com.example.Customer.Feedback.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class UserService {

    @Autowired
    UserRepo userRepo;


    public Response save(User user){
        User u=userRepo.save(user);
        Response response=new Response();
        response.setStatus("Success");
        response.setStatusMsg("User registered successfully, kindly login !");
        response.setPayload(user);
        return response;
    }

    public Response login(String userName, String password){
        Response response=new Response();
        System.out.println(userName);
        User user=userRepo.findByUsername(userName);
        System.out.println(user);
        if(user!=null){
           boolean isValidCreds= user.getUsername().equalsIgnoreCase(userName) && user.getPassword().equalsIgnoreCase(password);
           if(isValidCreds){
               response.setPayload(user);
               response.setStatus("Success");
               response.setStatusMsg("Logged in successfully");
           }else{
               response.setStatus("Failure");
               response.setStatusMsg("Login failed");
               response.setPayload(isValidCreds);
           }


        }else {
            throw new RuntimeException("Username not found, kindly register");
        }
        return response;
    }



}
