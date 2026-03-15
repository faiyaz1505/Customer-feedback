package com.example.Customer.Feedback.controller;

import com.example.Customer.Feedback.dto.LoginRequestBody;
import com.example.Customer.Feedback.dto.Response;
import com.example.Customer.Feedback.entity.Feedback;
import com.example.Customer.Feedback.entity.User;
import com.example.Customer.Feedback.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@CrossOrigin("*")
public class UserController {

    @Autowired
    UserService userService;

    @PostMapping("/register")
    public ResponseEntity<Response> registerUser(@RequestBody User user){
        return new ResponseEntity<>(userService.save(user), HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<Response> login(@RequestBody LoginRequestBody loginRequestBody){
        return  new ResponseEntity<>(userService.login(loginRequestBody.getUsername(),loginRequestBody.getPassword()),HttpStatus.OK);
    }


}
