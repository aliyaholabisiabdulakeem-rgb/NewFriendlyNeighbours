package com.friendlyNeighbours.exceptions;

public class MaintenanceIssueNotFoundException extends RuntimeException {
    public MaintenanceIssueNotFoundException(String message) {
        super(message);
    }
}
