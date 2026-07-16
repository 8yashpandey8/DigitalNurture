package com.cognizant.dn5.mockito;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceStubbingTest {

    @Mock
    private UserRepository userRepository;

    private UserService userService;

    @BeforeEach
    void setUp() {
        userService = new UserService(userRepository);
    }

    @Test
    void getUserName_userExists_returnsName() {
        // Stub: when findById(1) is called, return a user
        when(userRepository.findById(1))
            .thenReturn(Optional.of(new User(1, "Alice", "alice@example.com")));

        String name = userService.getUserName(1);

        assertEquals("Alice", name);
    }

    @Test
    void getUserName_userNotFound_returnsUnknown() {
        // Stub: return empty Optional
        when(userRepository.findById(99)).thenReturn(Optional.empty());

        assertEquals("Unknown", userService.getUserName(99));
    }

    @Test
    void registerUser_emailAlreadyExists_throwsException() {
        User newUser = new User(0, "Bob", "existing@example.com");
        when(userRepository.existsByEmail("existing@example.com")).thenReturn(true);

        assertThrows(IllegalStateException.class, () -> userService.registerUser(newUser));
    }

    @Test
    void registerUser_newEmail_savesUser() {
        User newUser = new User(0, "Carol", "carol@example.com");
        User savedUser = new User(5, "Carol", "carol@example.com");

        when(userRepository.existsByEmail("carol@example.com")).thenReturn(false);
        when(userRepository.save(newUser)).thenReturn(savedUser);

        User result = userService.registerUser(newUser);

        assertEquals(5, result.id());
        assertEquals("Carol", result.name());
    }

    @Test
    void stubThrowsException_whenRepositoryFails() {
        when(userRepository.findById(anyInt()))
            .thenThrow(new RuntimeException("DB connection failed"));

        assertThrows(RuntimeException.class, () -> userService.getUserName(1));
    }
}
