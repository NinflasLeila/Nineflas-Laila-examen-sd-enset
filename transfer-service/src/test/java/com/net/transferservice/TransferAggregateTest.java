package com.net.transferservice;

import com.net.transferservice.api.*;
import com.net.transferservice.command.TransferAggregate;
import com.net.transferservice.enums.TransferType;
import org.axonframework.test.aggregate.AggregateTestFixture;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;

class TransferAggregateTest {

    private AggregateTestFixture<TransferAggregate> fixture;
    private final LocalDate date = LocalDate.of(2026, 12, 7);

    private TransferCreatedEvent created() {
        return new TransferCreatedEvent("t1", "b1", "RIB1", 500, "Loyer", date, TransferType.NORMAL);
    }

    @BeforeEach
    void setUp() {
        fixture = new AggregateTestFixture<>(TransferAggregate.class);
    }

    @Test
    void shouldCreateTransfer() {
        fixture.givenNoPriorActivity()
               .when(new CreateTransferCommand("t1", "b1", "RIB1", 500, "Loyer", date, TransferType.NORMAL))
               .expectEvents(created());
    }

    @Test
    void shouldRejectAmountLessOrEqual100() {
        fixture.givenNoPriorActivity()
               .when(new CreateTransferCommand("t1", "b1", "RIB1", 100, "Test", date, TransferType.NORMAL))
               .expectException(IllegalArgumentException.class);
    }

    @Test
    void shouldRejectInsufficientBalance() {
        fixture.givenNoPriorActivity()
               .when(new CreateTransferCommand("t1", "b1", "RIB1", 200_000, "Test", date, TransferType.NORMAL))
               .expectException(IllegalStateException.class);
    }

    @Test
    void pendingToExecuted() {
        fixture.given(created()).when(new ExecuteTransferCommand("t1"))
               .expectEvents(new TransferExecutedEvent("t1"));
    }

    @Test
    void pendingToRejected() {
        fixture.given(created()).when(new RejectTransferCommand("t1"))
               .expectEvents(new TransferRejectedEvent("t1"));
    }

    @Test
    void pendingToCanceled() {
        fixture.given(created()).when(new CancelTransferCommand("t1"))
               .expectEvents(new TransferCanceledEvent("t1"));
    }

    @Test
    void executedCannotBeCanceled() {
        fixture.given(created(), new TransferExecutedEvent("t1"))
               .when(new CancelTransferCommand("t1"))
               .expectException(IllegalStateException.class);
    }

    @Test
    void canceledCannotBeExecuted() {
        fixture.given(created(), new TransferCanceledEvent("t1"))
               .when(new ExecuteTransferCommand("t1"))
               .expectException(IllegalStateException.class);
    }

    @Test
    void rejectedCannotBeExecuted() {
        fixture.given(created(), new TransferRejectedEvent("t1"))
               .when(new ExecuteTransferCommand("t1"))
               .expectException(IllegalStateException.class);
    }
}
