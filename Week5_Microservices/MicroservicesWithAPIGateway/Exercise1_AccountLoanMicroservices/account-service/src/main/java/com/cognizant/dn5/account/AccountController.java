package com.cognizant.dn5.account;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    // In-memory store for demo
    private final Map<String, Account> accounts = new LinkedHashMap<>(Map.of(
        "ACC-001", new Account("ACC-001", "CUST-101", "SAVINGS",  50000.0, "ACTIVE"),
        "ACC-002", new Account("ACC-002", "CUST-101", "CURRENT",  25000.0, "ACTIVE"),
        "ACC-003", new Account("ACC-003", "CUST-102", "FD",      100000.0, "ACTIVE")
    ));

    @GetMapping
    public List<Account> getAllAccounts() {
        return new ArrayList<>(accounts.values());
    }

    @GetMapping("/{accountId}")
    public ResponseEntity<Account> getAccount(@PathVariable String accountId) {
        Account account = accounts.get(accountId);
        return account != null ? ResponseEntity.ok(account) : ResponseEntity.notFound().build();
    }

    @GetMapping("/customer/{customerId}")
    public List<Account> getByCustomer(@PathVariable String customerId) {
        return accounts.values().stream()
            .filter(a -> a.customerId().equals(customerId))
            .toList();
    }

    @GetMapping("/health")
    public Map<String, String> health() {
        return Map.of("service", "account-service", "status", "UP");
    }
}
