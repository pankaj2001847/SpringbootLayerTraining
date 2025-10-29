package com.training.service;

import com.training.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    UserRepository userRepository;



    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public void AddService(String key, String value) {
        userRepository.AddRepository(key, value);
    }
    public void GetService() {
        userRepository.GetRepository();
    }
}
