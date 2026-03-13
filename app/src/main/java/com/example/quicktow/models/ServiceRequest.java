package com.example.quicktow.models;

public class ServiceRequest {
    public String requestId, userId, location, vehicleType, vehicleModel, issue, status, providerId, paymentStatus;

    public ServiceRequest() {
    }

    public ServiceRequest(String requestId, String userId, String location, String vehicleType, String vehicleModel, String issue) {
        this.requestId = requestId;
        this.userId = userId;
        this.location = location;
        this.vehicleType = vehicleType;
        this.vehicleModel = vehicleModel;
        this.issue = issue;
        this.status = "pending"; // Default status
        this.paymentStatus = "unpaid"; // Default payment status
    }
}
