package main.application.payment.strategy;

import java.time.Instant;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import main.domain.models.TransactionModel;

public class CashPaymentStrategy implements PaymentStrategy {
      private static final Logger logger = LoggerFactory.getLogger(CashPaymentStrategy.class);
    @Override
    public void processPayment(TransactionModel transaction) {
        if(transaction.getAmount() == null || transaction.getAmount()<=0)
        {
            logger.warn("Invalid transaction amount for transactionId= "+transaction.getId());
            throw new IllegalArgumentException("Invalid transaction amount");
        }
        
        if(transaction.getTransactionDate() == null){
            transaction.setTransactionDate(Instant.now());
        }

        logger.info("Processing cash payment for transaction: " + transaction.getId());
    }

}
