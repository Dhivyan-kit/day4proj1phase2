package com.example.service;

import com.example.exception.InvalidAgeException;
import com.example.model.User;

public class UserService {

    public void registerUser(User user) throws InvalidAgeException {

        if (user.getAge() < 18) {
            throw new InvalidAgeException(
                    "User age must be 18 or above"
            );
        }

        System.out.println("User Registered Successfully");
        user.displayDetails();
    }
}