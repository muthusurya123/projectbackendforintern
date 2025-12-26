package com.examly.springapp.service;

import com.examly.springapp.model.User;
import com.examly.springapp.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl {

    private final UserRepository repository;

    public UserServiceImpl(UserRepository repository) {
        this.repository = repository;
    }

    public User getById(long id) {
        return repository.findById(id).orElse(null);
    }
    
    public List<User> getAll() {
        return repository.findAll();
    }
    
    public User create(User user) {
        return repository.save(user);
    }
    
    public User update(long id, User user) {
        if (repository.existsById(id)) {
            user.setUserId(id);
            return repository.save(user);
        }
        return null;
    }
    
    public void delete(long id) {
        repository.deleteById(id);
    }
}