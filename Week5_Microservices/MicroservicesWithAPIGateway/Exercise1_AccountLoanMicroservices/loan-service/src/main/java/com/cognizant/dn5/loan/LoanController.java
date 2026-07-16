package com.cognizant.dn5.loan;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/loans")
public class LoanController {

    private final Map<String, Loan> loans = new LinkedHashMap<>(Map.of(
        "LN-001", new Loan("LN-001", "CUST-101", "HOME",      2500000.0, 8.5, 240, "ACTIVE"),
        "LN-002", new Loan("LN-002", "CUST-101", "CAR",        500000.0, 9.0,  60, "ACTIVE"),
        "LN-003", new Loan("LN-003", "CUST-102", "PERSONAL",   100000.0, 12.0, 24, "ACTIVE")
    ));

    @GetMapping
    public List<Loan> getAllLoans() {
        return new ArrayList<>(loans.values());
    }

    @GetMapping("/{loanId}")
    public ResponseEntity<Loan> getLoan(@PathVariable String loanId) {
        Loan loan = loans.get(loanId);
        return loan != null ? ResponseEntity.ok(loan) : ResponseEntity.notFound().build();
    }

    @GetMapping("/customer/{customerId}")
    public List<Loan> getByCustomer(@PathVariable String customerId) {
        return loans.values().stream()
            .filter(l -> l.customerId().equals(customerId))
            .toList();
    }

    @GetMapping("/health")
    public Map<String, String> health() {
        return Map.of("service", "loan-service", "status", "UP");
    }
}
