package com.friendlyNeighbours.data.models;
import com.friendlyNeighbours.exceptions.InvalidLoginException;
import com.friendlyNeighbours.exceptions.UserNotFoundException;

public class User {
    private String userId;
    private String name;
    private String email;
    private String password;

    public User(String userId, String name, String email, String password) {
        this.userId = userId;
        this.name = name;
        this.email = email;
        this.password = password;
    }
    public boolean login() {
        if (userId == null) throw new UserNotFoundException("User not found");
        if (email == null || password == null) throw new InvalidLoginException("Invalid email or password");
        return true;
    }
    public void logout() {
        System.out.println(name + " logged out");
    }
    public String getUserId() {
        return userId;
    }
    public void setUserId(String userId) {
        this.userId = userId;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }
}