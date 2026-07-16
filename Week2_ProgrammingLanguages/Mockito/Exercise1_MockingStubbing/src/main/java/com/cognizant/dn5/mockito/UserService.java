package com.cognizant.dn5.mockito;

import java.util.Optional;

public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public String getUserName(int userId) {
        return userRepository.findById(userId)
            .map(User::name)
            .orElse("Unknown");
    }

    public User registerUser(User user) {
        if (userRepository.existsByEmail(user.email())) {
            throw new IllegalStateException("Email already in use: " + user.email());
        }
        return userRepository.save(user);
    }
}
