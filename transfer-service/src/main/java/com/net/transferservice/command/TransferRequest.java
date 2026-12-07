package com.net.transferservice.command;

import com.net.transferservice.enums.TransferType;
import java.time.LocalDate;

public record TransferRequest(String beneficiaryId, String ribDebite, double montant,
                              String description, LocalDate date, TransferType type) {}
