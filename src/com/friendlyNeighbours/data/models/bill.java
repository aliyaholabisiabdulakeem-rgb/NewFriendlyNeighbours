package com.friendlyNeighbours.data.models;

import com.friendlyNeighbours.exceptions.InvalidAmountException;
import java.util.Date;

public class bill {
    private String month;
    private double amount;
    private Date dueDate;


    public bill(String month, double amount, Date dueDate) {
        if (amount <= 0) {
            throw new InvalidAmountException("Amount must be greater than zero");
        }
        this.month = month;
        this.amount = amount;
        this.dueDate = dueDate;
    }

    public String getMonth() {
        return month;
    }

    public void setMonth(String month) {
        this.month = month;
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

    public Date getDueDate() {
        return dueDate;
    }

    public void setDueDate(Date dueDate) {
        this.dueDate = dueDate;
    }

    public void generate() {
        System.out.println("Bill generated for " + month);
    }

    public void view() {
        System.out.println("Bill for " + month + ": " + amount);
    }
}