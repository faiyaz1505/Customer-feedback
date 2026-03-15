package com.example.Customer.Feedback.exception;


import com.example.Customer.Feedback.dto.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.ArrayList;
import java.util.List;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler
    public ResponseEntity<Response> runtimeException(RuntimeException e){
        Response response= new Response();
        response.setStatus("Failure");
        response.setStatusMsg("Some error occurred");
        List<String> error=new ArrayList<>();
        error.add(e.getMessage());
        response.setErrors(error);
        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);

    }

    @ExceptionHandler
    public ResponseEntity<Response> exception(Exception e){
        Response response= new Response();
        response.setStatus("Failure");
        response.setStatusMsg("Some error occurred");
        List<String> error=new ArrayList<>();
        error.add(e.getMessage());
        response.setErrors(error);
        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);

    }
}
