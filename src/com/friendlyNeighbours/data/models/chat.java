package com.friendlyNeighbours.data.models;

import com.friendlyNeighbours.exceptions.ChatNotFoundException;

public class chat {
    private String chatId;


    public chat() {
        this.chatId = chatId;
    }

    public String getChatId() {
        return chatId;
    }

    public void setChatId(String chatId) {
        this.chatId = chatId;
    }

    public void sendMessage() {
        if (chatId == null) {
            throw new ChatNotFoundException("Chat not found");
        }
        System.out.println("Message sent in chat: " + chatId);
    }

    public void viewMessage() {
        if (chatId == null) {
            throw new ChatNotFoundException("Chat not found");
        }
        System.out.println("Viewing messages in chat: " + chatId);
    }
}