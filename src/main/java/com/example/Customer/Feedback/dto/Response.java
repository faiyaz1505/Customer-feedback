package com.example.Customer.Feedback.dto;

import java.util.List;

public class Response {
    private String status;
    private String statusMsg;
    private List<String> errors;
    private Object payload;


    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getStatusMsg() {
        return statusMsg;
    }

    public void setStatusMsg(String statusMsg) {
        this.statusMsg = statusMsg;
    }

    public List<String> getErrors() {
        return errors;
    }

    public void setErrors(List<String> errors) {
        this.errors = errors;
    }

    public Object getPayload() {
        return payload;
    }

    public void setPayload(Object payload) {
        this.payload = payload;
    }

    public Response(String status, String statusMsg, List<String> errors, Object payload) {
        this.status = status;
        this.statusMsg = statusMsg;
        this.errors = errors;
        this.payload = payload;
    }

    public Response() {
    }
}
