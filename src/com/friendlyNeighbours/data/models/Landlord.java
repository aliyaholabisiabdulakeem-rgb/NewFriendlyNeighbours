package com.friendlyNeighbours.data.models;

import com.friendlyNeighbours.exceptions.InvalidAmountException;
import com.friendlyNeighbours.exceptions.LandLordNotFoundException;
import com.friendlyNeighbours.exceptions.TenantNotFoundException;
import java.util.Date;

public class Landlord extends User {
    private String landlordId;

    public Landlord(String userId, String name, String email, String password, String landlordId) {
        super(userId, name, email, password);
        this.landlordId = landlordId;
    }

    public String getLandlordId() {
        return landlordId;
    }

    public void setLandlordId(String landlordId) {
        this.landlordId = landlordId;
    }

    public void registerTenant(Tenant tenant) {
        if (landlordId == null) {
            throw new LandLordNotFoundException("Landlord not found");
        }
        if (tenant == null) {
            throw new TenantNotFoundException("Tenant not found");
        }
        System.out.println("Tenant registered: " + tenant.getName());
    }

    public void recordPayment(double amount) {
        if (amount <= 0) {
            throw new InvalidAmountException("Amount must be greater than zero");
        }
        System.out.println("Payment recorded: " + amount);
    }

    public bill generateMonthlyBill(String month, double amount, Date dueDate) {
        if (amount <= 0) {
            throw new InvalidAmountException("Amount must be greater than zero");
        }
        return new bill(month, amount, dueDate);
    }

    public void sendReminder() {
        if (landlordId == null) {
            throw new LandLordNotFoundException("Landlord not found");
        }
        System.out.println("Reminder sent");
    }
}