package com.net.beneficiaryservice.command;



import com.net.beneficiaryservice.api.BeneficiaryCreatedEvent;
import com.net.beneficiaryservice.api.BeneficiaryUpdatedEvent;
import com.net.beneficiaryservice.api.CreateBeneficiaryCommand;
import com.net.beneficiaryservice.api.UpdateBeneficiaryCommand;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

@Aggregate
public class BeneficiaryAggregate {

    @AggregateIdentifier
    private String id;

    protected BeneficiaryAggregate() {}

    @CommandHandler
    public BeneficiaryAggregate(CreateBeneficiaryCommand cmd) {
        checkRib(cmd.rib());
        AggregateLifecycle.apply(new BeneficiaryCreatedEvent(
                cmd.id(), cmd.nom(), cmd.prenom(), cmd.rib(), cmd.type()));
    }

    @CommandHandler
    public void handle(UpdateBeneficiaryCommand cmd) {
        checkRib(cmd.rib());
        AggregateLifecycle.apply(new BeneficiaryUpdatedEvent(
                cmd.id(), cmd.nom(), cmd.prenom(), cmd.rib(), cmd.type()));
    }

    @EventSourcingHandler
    public void on(BeneficiaryCreatedEvent event) {
        this.id = event.id();
    }

    private void checkRib(String rib) {
        if (!callRibValidationService(rib)) {
            throw new IllegalArgumentException("RIB invalide : " + rib);
        }
    }

    // Simulation du service REST de validation du RIB (24 chiffres)
    private boolean callRibValidationService(String rib) {
        return rib != null && rib.matches("\\d{24}");
    }
}
