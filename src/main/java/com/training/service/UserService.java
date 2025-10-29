package com.training.service;

import com.training.database.User;
import com.training.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class UserService {
    UserRepository userRepository;



    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public void AddService(String key, User value) {
        userRepository.AddRepository(key, value);
    }
    public Map<String,User> GetService() {
        return userRepository.GetRepository();
    }
}
