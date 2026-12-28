package com.friendlyNeighbours.data.models;

import com.friendlyNeighbours.exceptions.InvalidAmountException;
import java.util.Date;

public class paymentHistory {
    private double totalPaid;
    private Date datePaid;


    public paymentHistory(double totalPaid, Date datePaid) {
        if (totalPaid < 0) {
            throw new InvalidAmountException("Amount cannot be negative");
        }
        this.totalPaid = totalPaid;
        this.datePaid = datePaid;
    }

    public double getTotalPaid() {
        return totalPaid;
    }

    public void setTotalPaid(double totalPaid) {
        if (totalPaid < 0) {
            throw new InvalidAmountException("Amount cannot be negative");
        }
        this.totalPaid = totalPaid;
    }

    public Date getDatePaid() {
        return datePaid;
    }

    public void setDatePaid(Date datePaid) {
        this.datePaid = datePaid;
    }

    public void viewHistory() {
        System.out.println("Total paid: " + totalPaid);
    }

    public void updateHistory() {
        System.out.println("Payment history updated");
    }
}