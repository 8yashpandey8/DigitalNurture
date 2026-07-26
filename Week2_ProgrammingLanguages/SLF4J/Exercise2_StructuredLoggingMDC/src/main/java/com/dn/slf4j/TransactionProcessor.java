package com.dn.slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import java.util.UUID;

public class TransactionProcessor {
    private static final Logger logger = LoggerFactory.getLogger(TransactionProcessor.class);

    public void processTransaction(String accountId, double amount) {
        String transactionId = UUID.randomUUID().toString();
        // Put transactionId into MDC
        MDC.put("transactionId", transactionId);
        try {
            logger.info("Starting transaction for account {} with amount {}", accountId, amount);
            // Simulate processing
            performTransfer(accountId, amount);
            logger.info("Transaction completed successfully.");
        } catch (Exception e) {
            logger.error("Transaction failed.", e);
        } finally {
            // Always clear MDC to prevent memory leaks
            MDC.clear();
        }
    }

    private void performTransfer(String accountId, double amount) {
        logger.debug("Executing database transfer operations.");
    }
}
