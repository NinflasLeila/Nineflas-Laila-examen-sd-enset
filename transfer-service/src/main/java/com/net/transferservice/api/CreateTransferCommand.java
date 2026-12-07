package com.net.transferservice.api;

import com.net.transferservice.enums.TransferType;
import org.axonframework.modelling.command.TargetAggregateIdentifier;
import java.time.LocalDate;

public record CreateTransferCommand(
        @TargetAggregateIdentifier String id,
        String beneficiaryId, String ribDebite, double montant,
        String description, LocalDate date, TransferType type) {}
