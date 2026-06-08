package main.application.payment.strategy;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import main.domain.models.TransactionModel;

public class WirePaymentStrategy implements PaymentStrategy {
    private static final Logger logger = LoggerFactory.getLogger(WirePaymentStrategy.class);
    @Override
    public void processPayment(TransactionModel transaction) {
        if (transaction.getAmount()==null || transaction.getAmount() <=0) {
            logger.warn("Invalid transaction amount for transactionId= " + transaction.getId());
            throw new IllegalArgumentException("Invalid transaction amount");
        }
        else if(transaction.getAmount() <100) {
            logger.warn("Wire payment amount doesnt reach minimum limit for transactionId= " + transaction.getId());
            throw new IllegalArgumentException("Wire payment amount doesnt reach minimum limit");
        }
        if(transaction.getTransactionDate() == null){
            transaction.setTransactionDate(java.time.Instant.now());
        }
        logger.info("Processing wire payment for transaction: " + transaction.getId());
    }

}
