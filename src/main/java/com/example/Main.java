package com.example;

import java.util.Scanner;

import com.example.exception.InvalidAgeException;
import com.example.model.User;
import com.example.service.UserService;

public class Main {

    public static void main(String[] args) throws InvalidAgeException {

        try (Scanner scanner = new Scanner(System.in)) {
            UserService userService = new UserService();
            
            while (true) {
                
                System.out.println("\nEnter username (type exit to stop): ");
                
                String username = scanner.nextLine();
                
                if (username.equalsIgnoreCase("exit")) {
                    break;
                }
                
                System.out.println("Enter age: ");
                
                int age = scanner.nextInt();
                
                scanner.nextLine();
                
                User user = new User(username, age);
                
                userService.registerUser(user);
            }
        }

        System.out.println("Application Ended");
    }
}