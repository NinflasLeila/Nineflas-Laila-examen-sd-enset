package com.net.transferservice.api;

import com.net.transferservice.enums.TransferType;
import java.time.LocalDate;

public record TransferCreatedEvent(
        String id, String beneficiaryId, String ribDebite, double montant,
        String description, LocalDate date, TransferType type) {}
