package com.cognizant.dn5.logging;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BankTransactionService {

    private static final Logger log = LoggerFactory.getLogger(BankTransactionService.class);

    public void processTransaction(String txnId, double amount, String accountId) {
        log.trace("processTransaction() called – txnId={}, amount={}, accountId={}",
                txnId, amount, accountId);

        log.debug("Starting transaction processing for txnId={}", txnId);

        if (amount <= 0) {
            log.warn("Transaction {} has non-positive amount: {}. Possible data issue.", txnId, amount);
            throw new IllegalArgumentException("Transaction amount must be positive, got: " + amount);
        }

        if (amount > 1_000_000) {
            log.warn("High-value transaction detected: txnId={}, amount={}. Flagging for review.",
                    txnId, amount);
        }

        try {
            // Simulate DB operation
            simulateDatabaseWrite(txnId, amount, accountId);
            log.info("Transaction {} processed successfully for account {}. Amount: {}",
                    txnId, accountId, amount);
        } catch (Exception e) {
            log.error("Failed to process transaction {}. Account: {}, Amount: {}. Error: {}",
                    txnId, accountId, amount, e.getMessage(), e);
            throw new RuntimeException("Transaction processing failed", e);
        }
    }

    private void simulateDatabaseWrite(String txnId, double amount, String accountId) {
        log.debug("Writing to DB: txnId={}, account={}, amount={}", txnId, accountId, amount);
        // Simulate: throw exception for test account
        if ("INVALID-ACCOUNT".equals(accountId)) {
            throw new RuntimeException("Account not found in database");
        }
        // Simulate processing delay
        log.trace("DB write complete for txnId={}", txnId);
    }

    public void performBatchOperation(int count) {
        log.info("Starting batch operation for {} transactions", count);
        for (int i = 0; i < count; i++) {
            log.debug("Processing batch item {}/{}", i + 1, count);
        }
        log.info("Batch operation complete. Processed {} items.", count);
    }
}
