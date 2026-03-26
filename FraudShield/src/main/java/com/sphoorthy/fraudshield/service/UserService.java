package com.sphoorthy.fraudshield.service;

import com.sphoorthy.fraudshield.model.User;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserService {

    private final List<User> users = new ArrayList<>();

    public UserService() {
        users.add(new User(1L, "Sphoorthy", "sphoorthy@example.com"));
        users.add(new User(2L, "Anaisha", "anaisha@example.com"));
    }

    public List<User> getAllUsers() {
        return users;
    }

    public User addUser(User user) {
        users.add(user);
        return user;
    }
}