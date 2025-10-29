package com.training.controller;

import com.training.database.User;
import com.training.service.UserService;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;

import java.util.Map;

@Component
public class UserInterface {
    UserService userService;

    public UserInterface(UserService userService) {
        this.userService = userService;
    }
    public void AddController(String key, User value) {
        userService.AddService(key, value);
    }
    public Map<String,User> GetController() {
        return userService.GetService();
    }
}
