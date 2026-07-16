package com.cognizant.dn5.logging;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LoggingDemo {

    private static final Logger log = LoggerFactory.getLogger(LoggingDemo.class);

    public static void main(String[] args) {
        log.info("=== SLF4J + Logback Logging Demo ===");

        BankTransactionService service = new BankTransactionService();

        // Successful transaction
        service.processTransaction("TXN-001", 5000.0, "ACC-1001");

        // High-value transaction (triggers WARN)
        service.processTransaction("TXN-002", 1_500_000.0, "ACC-1002");

        // Invalid transaction amount (triggers WARN + exception)
        try {
            service.processTransaction("TXN-003", -100.0, "ACC-1003");
        } catch (IllegalArgumentException e) {
            log.error("Caught expected exception: {}", e.getMessage());
        }

        // Failed DB operation (triggers ERROR)
        try {
            service.processTransaction("TXN-004", 200.0, "INVALID-ACCOUNT");
        } catch (RuntimeException e) {
            log.error("Caught runtime exception from failed transaction: {}", e.getMessage());
        }

        // Batch operation
        service.performBatchOperation(5);

        log.info("Demo complete.");
    }
}
