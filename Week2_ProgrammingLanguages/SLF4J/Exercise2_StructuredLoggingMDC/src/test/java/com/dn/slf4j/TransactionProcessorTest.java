package com.dn.slf4j;
import org.junit.jupiter.api.Test;

public class TransactionProcessorTest {
    @Test
    void testProcessTransaction() {
        TransactionProcessor processor = new TransactionProcessor();
        processor.processTransaction("ACC-12345", 500.00);
        processor.processTransaction("ACC-98765", 150.00);
    }
}
