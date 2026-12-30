package com.friendlyNeighbours.data.repositories;

import com.friendlyNeighbours.data.models.User;
import java.util.List;

public interface UserRepository {

    User save(User user);

    User findById(String userId);

    User findByEmail(String email);

    List<User> findAll();

    public void deleteById(String userId);

    long count();
    boolean existsByEmail(String email);
}