package org.example.service;

import org.example.entity.User;

import java.util.List;

public interface UserService {
    List<User> getAll();
    User getById(Long id);
    void save(User user);
    void delete(Long id);
}
