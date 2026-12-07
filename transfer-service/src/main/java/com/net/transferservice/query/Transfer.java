package com.net.transferservice.query;

import com.net.transferservice.enums.TransferStatus;
import com.net.transferservice.enums.TransferType;
import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class Transfer {

    @Id
    private String id;
    private String beneficiaryId;
    private String ribDebite;
    private double montant;
    private String description;
    private LocalDate date;
    @Enumerated(EnumType.STRING)
    private TransferType type;
    @Enumerated(EnumType.STRING)
    private TransferStatus status;

    protected Transfer() {}

    public Transfer(String id, String beneficiaryId, String ribDebite, double montant,
                    String description, LocalDate date, TransferType type, TransferStatus status) {
        this.id = id; this.beneficiaryId = beneficiaryId; this.ribDebite = ribDebite;
        this.montant = montant; this.description = description; this.date = date;
        this.type = type; this.status = status;
    }

    public String getId() { return id; }
    public String getBeneficiaryId() { return beneficiaryId; }
    public String getRibDebite() { return ribDebite; }
    public double getMontant() { return montant; }
    public String getDescription() { return description; }
    public LocalDate getDate() { return date; }
    public TransferType getType() { return type; }
    public TransferStatus getStatus() { return status; }
    public void setStatus(TransferStatus status) { this.status = status; }
}
