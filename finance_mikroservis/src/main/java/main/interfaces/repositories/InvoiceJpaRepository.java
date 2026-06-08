package main.interfaces.repositories;

import main.domain.models.InvoiceModel;
import main.domain.repositorys.InvoiceRepository;
import main.interfaces.mappers.InvoiceMapper;
import main.interfaces.persistance.InvoiceEntity;
import main.interfaces.projection.InvoicePaymentSummaryProjection;
import main.interfaces.repositories.spring.SpringInvoiceJpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class InvoiceJpaRepository implements InvoiceRepository {

    private final SpringInvoiceJpaRepository repository;
    private final InvoiceMapper mapper;

    public InvoiceJpaRepository(SpringInvoiceJpaRepository repository, InvoiceMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public InvoiceModel save(InvoiceModel invoiceModel) {
        InvoiceEntity entity = mapper.zaEntitet(invoiceModel);
        entity = repository.save(entity);
        return mapper.zaDomen(entity);
    }

    @Override
    public Optional<InvoiceModel> findById(Integer id) {
        return repository.findById(id).map(mapper::zaDomen);
    }

    @Override
    public List<InvoiceModel> findAll() {
        return repository.findAll()
                .stream()
                .map(mapper::zaDomen)
                .toList();
    }

    @Override
    public InvoiceModel update(InvoiceModel invoiceModel) {
        InvoiceEntity entity = mapper.zaEntitet(invoiceModel);
        repository.updateInvoice(entity.getId(),entity.getSubtotal(),entity.getTotalAmount(),entity.getStatus());
        return mapper.zaDomen(entity);
    }

    @Override
    public void delete(InvoiceModel invoiceModel) {
        InvoiceEntity entity = mapper.zaEntitet(invoiceModel);
        repository.delete(entity);
    }

    @Override
    public List<InvoiceModel> findAllByBookingId(Integer bookingId) {
        return repository.findAllByBookingId(bookingId).stream().map(mapper::zaDomen).toList();
    }

    @Override
    public Optional<InvoicePaymentSummaryProjection> findPaymentSummaryByInvoiceId(Integer invoiceId) {
        return repository.findPaymentSummaryByInvoiceId(invoiceId);
    }

}
