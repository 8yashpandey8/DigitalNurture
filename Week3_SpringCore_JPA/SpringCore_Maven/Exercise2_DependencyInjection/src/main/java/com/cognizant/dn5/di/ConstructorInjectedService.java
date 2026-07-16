package com.cognizant.dn5.di;

import org.springframework.stereotype.Service;

@Service
public class ConstructorInjectedService {
    private final MessageRepository messageRepository;

    // Spring automatically injects the dependency (no @Autowired needed on single constructor)
    public ConstructorInjectedService(MessageRepository messageRepository) {
        this.messageRepository = messageRepository;
    }

    public String getMessage(String key) {
        return "[Constructor-DI] " + messageRepository.fetchMessage(key);
    }
}
