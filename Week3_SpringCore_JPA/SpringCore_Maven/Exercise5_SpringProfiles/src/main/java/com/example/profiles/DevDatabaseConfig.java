package com.example.profiles;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("dev")
public class DevDatabaseConfig implements DatabaseConfig {
    @Override
    public String getEnvironment() {
        return "Development";
    }
}
