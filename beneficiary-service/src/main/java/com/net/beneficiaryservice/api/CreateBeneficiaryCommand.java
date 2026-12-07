package com.net.beneficiaryservice.api;

import com.net.beneficiaryservice.enums.PersonType;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

public record CreateBeneficiaryCommand(
        @TargetAggregateIdentifier String id,
        String nom, String prenom, String rib, PersonType type) {}
