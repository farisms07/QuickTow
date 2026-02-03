package com.example.quicktow;

public class MechanicResponse {
    private int id;
    private String mechanicName;
    private String complaintTitle;
    private String complaintDescription;
    private String estimatedCost;
    private String status;

    public MechanicResponse(int id, String mechanicName, String complaintTitle, String complaintDescription, String estimatedCost, String status) {
        this.id = id;
        this.mechanicName = mechanicName;
        this.complaintTitle = complaintTitle;
        this.complaintDescription = complaintDescription;
        this.estimatedCost = estimatedCost;
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public String getMechanicName() {
        return mechanicName;
    }

    public String getComplaintTitle() {
        return complaintTitle;
    }

    public String getComplaintDescription() {
        return complaintDescription;
    }

    public String getEstimatedCost() {
        return estimatedCost;
    }

    public String getStatus() {
        return status;
    }
}
