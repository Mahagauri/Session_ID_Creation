package com.example.auth.service;

import com.example.auth.entity.User;
import com.example.auth.repository.UserRepository;

import java.util.Optional;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    // Constructor Injection
    public UserService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }


    // Register User
    public String register(User user) {

        if (userRepository.findByEmail(user.getEmail()).isPresent()) {
            return "Email already registered";
        }

        // Hash password before storing in database
        user.setPassword(
                passwordEncoder.encode(user.getPassword())
        );

        userRepository.save(user);

        return "User registered successfully";
    }


    // Login User
    public String login(User user) {

        Optional<User> existingUser =
                userRepository.findByEmail(user.getEmail());

        // Check whether email exists
        if (existingUser.isEmpty()) {
            return "User not found!";
        }

        // Extract User object from Optional
        User foundUser = existingUser.get();

        // Compare entered password with stored BCrypt hash
        if (!passwordEncoder.matches(
                user.getPassword(),
                foundUser.getPassword())) {

            return "Invalid Password!";
        }

        return "Login Successful!";
    }
}