package com.training;

import com.training.configuation.AppConfig;
import com.training.controller.UserInterface;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("Hello World!");
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
        System.out.println("Spring Container is initialized");
        UserInterface userInterface = context.getBean(UserInterface.class);
        userInterface.AddController("Name", "John Doe");
        userInterface.GetController();
        }
    }