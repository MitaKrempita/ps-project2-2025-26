package main.application.payment.strategy;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import main.domain.models.TransactionModel;

public class CryptoPaymentStrategy implements PaymentStrategy {
      private static final Logger logger = LoggerFactory.getLogger(CryptoPaymentStrategy.class);
    @Override
    public void processPayment(TransactionModel transaction) {
        if(transaction.getAmount() == null || transaction.getAmount()<=0)
        {
            logger.warn("Invalid transaction amount for transactionId= " + transaction.getId());
            throw new IllegalArgumentException("Invalid transaction amount");
        }
            else if(transaction.getAmount() < 50) {
                logger.warn("Crypto payment amount doesnt reach minimum limit for transactionId= " + transaction.getId());
                throw new IllegalArgumentException("Crypto payment amount doesnt reach minimum limit");
            }
        if(transaction.getTransactionDate() == null){
            transaction.setTransactionDate(java.time.Instant.now());
        }
        logger.info("Processing crypto payment for transaction: " + transaction.getId());
    }

}
