package main.application.payment.strategy;

import java.time.Instant;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import main.domain.models.TransactionModel;

public class CardPaymentStrategy implements PaymentStrategy {
    private static final Logger logger = LoggerFactory.getLogger(CardPaymentStrategy.class);
    @Override
    public void processPayment(TransactionModel transaction) {
        if(transaction.getAmount() == null || transaction.getAmount()<=0)
        {
            logger.warn("Invalid transaction amount for transactionId= " + transaction.getId());
            throw new IllegalArgumentException("Invalid transaction amount");
        }
        else if(transaction.getAmount() > 10000) {
            logger.warn("Card payment amount exceeds limit for transactionId= " + transaction.getId());
            throw new IllegalArgumentException("Card payment amount exceeds limit");
        }
        if(transaction.getTransactionDate() == null){
            transaction.setTransactionDate(Instant.now());
        }
        logger.info("Processing card payment for transaction: " + transaction.getId());
    }

}
