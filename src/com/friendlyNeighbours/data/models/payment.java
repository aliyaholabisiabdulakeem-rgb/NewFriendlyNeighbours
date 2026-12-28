package com.friendlyNeighbours.data.models;

import com.friendlyNeighbours.exceptions.InvalidAmountException;
import com.friendlyNeighbours.exceptions.PaymentFailedException;
import java.util.Date;

public class payment {
    private double amount;
    private Date date;
    private String status;


    public payment(double amount, Date date, String status) {
        if (amount <= 0) {
            throw new InvalidAmountException("Amount must be greater than zero");
        }
        this.amount = amount;
        this.date = date;
        this.status = status;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        if (amount <= 0) {
            throw new InvalidAmountException("Amount must be greater than zero");
        }
        this.amount = amount;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void record() {
        if ("FAILED".equals(status)) {
            throw new PaymentFailedException("Payment failed");
        }
        System.out.println("Payment recorded: " + amount);
    }

    public void update() {
        if ("FAILED".equals(status)) {
            throw new PaymentFailedException("Payment failed");
        }
        System.out.println("Payment updated: " + amount);
    }
}