package main.application.payment.strategy;

import main.domain.models.TransactionModel;

public interface PaymentStrategy {
    void processPayment(TransactionModel transaction);
}
