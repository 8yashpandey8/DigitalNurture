package com.example.profiles;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("prod")
public class ProdDatabaseConfig implements DatabaseConfig {
    @Override
    public String getEnvironment() {
        return "Production";
    }
}
