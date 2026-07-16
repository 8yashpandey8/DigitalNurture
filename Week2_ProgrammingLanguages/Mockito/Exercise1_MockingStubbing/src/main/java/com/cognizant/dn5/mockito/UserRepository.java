package com.cognizant.dn5.mockito;

import java.util.Optional;

public interface UserRepository {
    Optional<User> findById(int id);
    boolean existsByEmail(String email);
    User save(User user);
}
