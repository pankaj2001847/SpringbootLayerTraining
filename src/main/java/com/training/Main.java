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
        userInterface.AddController("AIR0001", "John Doe");
        userInterface.AddController("AIR0002", "Smith Jane");
        userInterface.AddController("AIR0003", "Nick Fury");
        userInterface.GetController().forEach((k,v) -> System.out.println("Key: " + k + ", Value: " + v));
        }
    }