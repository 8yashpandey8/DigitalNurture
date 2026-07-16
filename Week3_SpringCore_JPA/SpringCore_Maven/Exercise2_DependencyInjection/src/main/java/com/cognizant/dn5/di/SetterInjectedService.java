package com.cognizant.dn5.di;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SetterInjectedService {
    private MessageRepository messageRepository;

    @Autowired
    public void setMessageRepository(MessageRepository messageRepository) {
        this.messageRepository = messageRepository;
    }

    public String getMessage(String key) {
        return "[Setter-DI] " + messageRepository.fetchMessage(key);
    }
}
