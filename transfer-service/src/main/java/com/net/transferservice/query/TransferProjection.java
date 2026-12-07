package com.net.transferservice.query;

import com.net.transferservice.api.*;
import com.net.transferservice.enums.TransferStatus;
import org.axonframework.eventhandling.EventHandler;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
public class TransferProjection {

    private final TransferRepository repository;

    public TransferProjection(TransferRepository repository) {
        this.repository = repository;
    }

    @EventHandler
    public void on(TransferCreatedEvent e) {
        repository.save(new Transfer(e.id(), e.beneficiaryId(), e.ribDebite(), e.montant(),
                e.description(), e.date(), e.type(), TransferStatus.PENDING));
    }

    @EventHandler
    public void on(TransferExecutedEvent e) { updateStatus(e.id(), TransferStatus.EXECUTED); }

    @EventHandler
    public void on(TransferRejectedEvent e) { updateStatus(e.id(), TransferStatus.REJECTED); }

    @EventHandler
    public void on(TransferCanceledEvent e) { updateStatus(e.id(), TransferStatus.CANCELED); }

    private void updateStatus(String id, TransferStatus status) {
        repository.findById(id).ifPresent(t -> {
            t.setStatus(status);
            repository.save(t);
        });
    }

    @QueryHandler
    public List<Transfer> handle(GetAllTransfersQuery q) {
        return repository.findAll();
    }

    @QueryHandler
    public Transfer handle(GetTransferByIdQuery q) {
        return repository.findById(q.id()).orElse(null);
    }
}
