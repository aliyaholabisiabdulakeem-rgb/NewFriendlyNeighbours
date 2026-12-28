package com.friendlyNeighbours.data.models;

import com.friendlyNeighbours.exceptions.MaintenanceIssueNotFoundException;

public class maintenanceIssue {
    private String description;
    private String status;


    public maintenanceIssue(String description, String status) {
        this.description = description;
        this.status = status;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void report() {
        if (description == null) {
            throw new MaintenanceIssueNotFoundException("Maintenance issue not found");
        }
        System.out.println("Issue reported: " + description);
    }

    public void resolve() {
        if (description == null) {
            throw new MaintenanceIssueNotFoundException("Maintenance issue not found");
        }
        this.status = "RESOLVED";
        System.out.println("Issue resolved: " + description);
    }
}