package com.friendlyNeighbours.data.models;

import com.friendlyNeighbours.exceptions.ChatNotFoundException;
import java.util.Date;

public class message {
    private String text;
    private Date timeStamp;



    public message(String text, Date timeStamp) {
        this.text = text;
        this.timeStamp = timeStamp;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public Date getTimeStamp() {
        return timeStamp;
    }

    public void setTimeStamp(Date timeStamp) {
        this.timeStamp = timeStamp;
    }

    public void send() {
        if (text == null) {
            throw new ChatNotFoundException("Chat not found");
        }
        System.out.println("Message sent: " + text);
    }
}