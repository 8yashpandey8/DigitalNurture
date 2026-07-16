package com.cognizant.dn5.account;

public record Account(
    String accountId,
    String customerId,
    String type,           // SAVINGS, CURRENT, FD
    double balance,
    String status          // ACTIVE, INACTIVE, FROZEN
) {}
