package com.friendlyNeighbours.data.models;

import com.friendlyNeighbours.exceptions.BillNotFoundException;
import java.util.Date;

public class reminder {
    private String message;
    private Date date;

    public reminder(String message, Date date) {
        this.message = message;
        this.date = date;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public void send() {
        if (message == null) {
            throw new BillNotFoundException("Bill not found");
        }
        System.out.println("Reminder sent: " + message);
    }

    public void receive() {
        System.out.println("Reminder received: " + message);
    }
}