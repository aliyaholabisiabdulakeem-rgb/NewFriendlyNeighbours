package com.friendlyNeighbours.data.models;

import com.friendlyNeighbours.exceptions.BillNotFoundException;
import com.friendlyNeighbours.exceptions.ChatNotFoundException;
import com.friendlyNeighbours.exceptions.MaintenanceIssueNotFoundException;

public class Tenant extends User {
    private String tenantId;
    private String houseNumber;


    public Tenant(String userId, String name, String email, String password, String tenantId, String houseNumber) {
        super(userId, name, email, password);
        this.tenantId = tenantId;
        this.houseNumber = houseNumber;
    }

    public String getTenantId() {
        return tenantId;
    }

    public void setTenantId(String tenantId) {
        this.tenantId = tenantId;
    }

    public String getHouseNumber() {
        return houseNumber;
    }

    public void setHouseNumber(String houseNumber) {
        this.houseNumber = houseNumber;
    }

    public void viewOutstandingPayment(bill bill) {
        if (bill == null) {
            throw new BillNotFoundException("Bill not found");
        }
        System.out.println("Outstanding payment: " + bill.getAmount());
    }

    public void viewPaymentHistory() {
        System.out.println("Viewing payment history");
    }

    public void reportMaintenance(maintenanceIssue issue) {
        if (issue == null) {
            throw new MaintenanceIssueNotFoundException("Maintenance issue not found");
        }
        issue.report();
    }

    public void chat(chat chat) {
        if (chat == null) {
            throw new ChatNotFoundException("Chat not found");
        }
        System.out.println("Chatting in chat: " + chat.getChatId());
    }
}