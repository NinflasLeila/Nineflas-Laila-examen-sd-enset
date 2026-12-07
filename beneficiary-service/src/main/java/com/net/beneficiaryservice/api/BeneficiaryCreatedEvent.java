package com.net.beneficiaryservice.api;

import com.net.beneficiaryservice.enums.PersonType;

public record BeneficiaryCreatedEvent(
        String id, String nom, String prenom, String rib, PersonType type) {}
