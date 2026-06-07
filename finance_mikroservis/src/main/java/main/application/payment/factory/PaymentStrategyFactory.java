package main.application.payment.factory;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import main.application.payment.strategy.CardPaymentStrategy;
import main.application.payment.strategy.CashPaymentStrategy;
import main.application.payment.strategy.CryptoPaymentStrategy;
import main.application.payment.strategy.PaymentStrategy;
import main.application.payment.strategy.WirePaymentStrategy;

@Component
public class PaymentStrategyFactory {
    private static final Logger logger = LoggerFactory.getLogger(PaymentStrategyFactory.class);
    public PaymentStrategy create(String paymentMethod)
    {
        if(paymentMethod == null || paymentMethod.isBlank()) {
            logger.warn("Payment method is null or empty");
            throw new IllegalArgumentException("Payment method cannot be null or empty");
        }
        if(paymentMethod.equalsIgnoreCase("cash"))
            return new CashPaymentStrategy();
        if(paymentMethod.equalsIgnoreCase("card"))
            return new CardPaymentStrategy();
        if(paymentMethod.equalsIgnoreCase("wire"))
            return new WirePaymentStrategy();
        if(paymentMethod.equalsIgnoreCase("crypto"))
            return new CryptoPaymentStrategy();
        
        logger.warn("Invalid payment method provided: " + paymentMethod);
        throw new IllegalArgumentException("Invalid payment method: " + paymentMethod);
    }

}
