package com.cognizant.dn5.loan;

public record Loan(
    String loanId,
    String customerId,
    String type,            // HOME, CAR, PERSONAL, EDUCATION
    double amount,
    double interestRate,
    int tenureMonths,
    String status           // ACTIVE, CLOSED, DEFAULTED
) {}
