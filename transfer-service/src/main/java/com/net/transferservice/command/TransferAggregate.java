package com.net.transferservice.command;

import com.net.transferservice.api.*;
import com.net.transferservice.enums.TransferStatus;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

@Aggregate
public class TransferAggregate {

    @AggregateIdentifier
    private String id;
    private TransferStatus status;

    protected TransferAggregate() {}

    @CommandHandler
    public TransferAggregate(CreateTransferCommand cmd) {
        if (cmd.montant() <= 100) {
            throw new IllegalArgumentException("Le montant doit etre strictement superieur a 100 DH");
        }
        if (getSolde(cmd.ribDebite()) < cmd.montant()) {
            throw new IllegalStateException("Solde insuffisant");
        }
        AggregateLifecycle.apply(new TransferCreatedEvent(
                cmd.id(), cmd.beneficiaryId(), cmd.ribDebite(),
                cmd.montant(), cmd.description(), cmd.date(), cmd.type()));
    }

    @CommandHandler
    public void handle(ExecuteTransferCommand cmd) {
        checkPending();
        AggregateLifecycle.apply(new TransferExecutedEvent(id));
    }

    @CommandHandler
    public void handle(RejectTransferCommand cmd) {
        checkPending();
        AggregateLifecycle.apply(new TransferRejectedEvent(id));
    }

    @CommandHandler
    public void handle(CancelTransferCommand cmd) {
        checkPending();
        AggregateLifecycle.apply(new TransferCanceledEvent(id));
    }

    @EventSourcingHandler
    public void on(TransferCreatedEvent e) {
        this.id = e.id();
        this.status = TransferStatus.PENDING;
    }

    @EventSourcingHandler
    public void on(TransferExecutedEvent e) { this.status = TransferStatus.EXECUTED; }

    @EventSourcingHandler
    public void on(TransferRejectedEvent e) { this.status = TransferStatus.REJECTED; }

    @EventSourcingHandler
    public void on(TransferCanceledEvent e) { this.status = TransferStatus.CANCELED; }

    // Seul l'etat PENDING peut evoluer
    private void checkPending() {
        if (status != TransferStatus.PENDING) {
            throw new IllegalStateException("Transition interdite depuis l'etat " + status);
        }
    }

    // Simulation de la verification du solde
    private double getSolde(String rib) {
        return 100_000;
    }
}
