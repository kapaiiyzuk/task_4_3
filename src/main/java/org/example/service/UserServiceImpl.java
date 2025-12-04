package org.example.service;

import org.example.entity.User;
import org.example.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {
    private final UserRepository repo;

    public UserServiceImpl(UserRepository repo) {
        this.repo = repo;
    }

    @Override
    @Transactional(readOnly = true)
    public List<User> getAll() {
        return repo.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public User getById(Long id) {
        return repo.findById(id);
    }

    @Override
    @Transactional
    public void save(User user) {
        repo.save(user);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        repo.delete(id);
    }
}
