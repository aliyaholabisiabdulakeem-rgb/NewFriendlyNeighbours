package com.friendlyNeighbours.data.repositories;

import com.friendlyNeighbours.data.models.User;
import java.util.ArrayList;
import java.util.List;

public class UserRepositoryImpl implements UserRepository {
    private final List<User> users = new ArrayList<>();
    private int nextId = 1;

    public User save(User user) {
        if (user.getUserId() == null) {
            user.setUserId(String.valueOf(nextId++));
            users.add(user);
        }
        return user;
    }
    public User findById(String userId) {
        for (User user : users) {
            if (user.getUserId().equals(userId)) return user;
        }
        return null;
    }
    public User findByEmail(String email) {
        for (User user : users) {
            if (user.getEmail().equalsIgnoreCase(email)) return user;
        }
        return null;
    }
    public List<User> findAll() { return users; }
    public void deleteById(String userId) {
        User user = findById(userId);
        if (user != null) users.remove(user);
    }
    public long count() { return users.size(); }
}