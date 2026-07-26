package com.example.profiles;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(SpringExtension.class)
@ContextConfiguration(classes = AppConfig.class)
@ActiveProfiles("dev")
public class SpringProfilesDevTest {

    @Autowired
    private DatabaseConfig databaseConfig;

    @Test
    public void testDevProfile() {
        assertEquals("Development", databaseConfig.getEnvironment());
    }
}
