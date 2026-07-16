package com.cognizant.dn5.di;

import org.springframework.stereotype.Repository;
import java.util.Map;

@Repository
public class InMemoryMessageRepository implements MessageRepository {
    private final Map<String, String> store = Map.of(
        "welcome", "Welcome to Cognizant Digital Nurture 5.0!",
        "goodbye", "Thank you for using our platform!"
    );

    @Override
    public String fetchMessage(String key) {
        return store.getOrDefault(key, "Message not found");
    }
}
