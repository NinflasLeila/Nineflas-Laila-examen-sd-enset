package com.net.beneficiaryservice.command;


import com.net.beneficiaryservice.enums.PersonType;

public record BeneficiaryRequest(String nom, String prenom, String rib, PersonType type) {}
