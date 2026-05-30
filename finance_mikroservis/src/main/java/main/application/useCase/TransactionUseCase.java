package main.application.useCase;

import main.application.messaging.publisher.FinanceEventPublisher;
import main.application.payment.factory.PaymentStrategyFactory;
import main.application.payment.strategy.PaymentStrategy;
import main.domain.models.InvoiceModel;
import main.domain.models.PaymentMethodModel;
import main.domain.models.TransactionModel;
import main.domain.repositorys.TransactionRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TransactionUseCase {
    private final TransactionRepository repository;
    private final PaymentMethodUseCase paymentMethodUseCase;
    private final PaymentStrategyFactory paymentStrategyFactory;
    private final InvoiceUseCase invoiceUseCase;
    private final FinanceEventPublisher financeEventPublisher;
    public TransactionUseCase(TransactionRepository repository, PaymentMethodUseCase paymentMethodUseCase, PaymentStrategyFactory paymentStrategyFactory, InvoiceUseCase invoiceUseCase, FinanceEventPublisher financeEventPublisher) {
        this.repository = repository;
        this.paymentMethodUseCase = paymentMethodUseCase;
        this.paymentStrategyFactory = paymentStrategyFactory;
        this.invoiceUseCase = invoiceUseCase;
        this.financeEventPublisher = financeEventPublisher;
    }
    public TransactionModel save(TransactionModel transactionModel) {
        PaymentMethodModel model = paymentMethodUseCase.findById(transactionModel.getPaymentMethodId())
                        .orElseThrow(() -> new IllegalArgumentException("Invalid payment method"));
        if(!model.getActive())
            throw new IllegalArgumentException("Payment method is not active");
        PaymentStrategy paymentStrategy = paymentStrategyFactory.create(model.getMethodName());
        paymentStrategy.processPayment(transactionModel);
       var summary = invoiceUseCase.findPaymentSummaryByInvoiceId(transactionModel.getInvoiceId())
        .orElseThrow(() -> new IllegalArgumentException("Invalid invoice"));
        if(summary.getRemainingAmount() < transactionModel.getAmount())
            throw new IllegalArgumentException("Transaction amount exceeds remaining invoice amount");
        TransactionModel saved = repository.save(transactionModel);
        InvoiceModel invoice = invoiceUseCase.findById(saved.getInvoiceId())
                .orElseThrow(() -> new IllegalArgumentException("Invalid invoice"));
        financeEventPublisher.publishPaymentRecorded(saved, invoice);
        return saved;
    }
    public List<TransactionModel> findAll() {
        return repository.findAll();
    }
    public Optional<TransactionModel> findById(Integer id) {
        return repository.findById(id);
    }
    public void delete(Integer id) {
        repository.delete(id);
    }
    public TransactionModel update(TransactionModel transactionModel) {
        return repository.update(transactionModel);
    }
}
