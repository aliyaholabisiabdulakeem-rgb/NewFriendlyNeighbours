package com.friendlyNeighbours.data.repositories;

import com.friendlyNeighbours.data.models.User;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class UserRepositoryImpl implements UserRepository {

    private List<User> users = new ArrayList<>();

    @Override
    public User save(User user) {
        if (user.getUserId() == null) {
            user.setUserId(UUID.randomUUID().toString());
            users.add(user);
            return user;
        }
        User existing = findById(user.getUserId());
        if (existing == null) {
            users.add(user);
        } else {
            users.remove(existing);
            users.add(user);
        }
        return user;
    }

    @Override
    public User findById(String userId) {
        for (User user : users) {
            if (user.getUserId().equals(userId)) {
                return user;
            }
        }
        return null;
    }

    @Override
    public User findByEmail(String email) {
        for (User user : users) {
            if (user.getEmail().equalsIgnoreCase(email)) {
                return user;
            }
        }
        return null;
    }

    @Override
    public boolean existsByEmail(String email) {
        return findByEmail(email) != null;
    }

    @Override
    public List<User> findAll() {
        return users;
    }

    @Override
    public void deleteById(String userId) {
        User user = findById(userId);
        if (user != null) {
            users.remove(user);
        }
    }

    @Override
    public long count() {
        return users.size();
    }

}