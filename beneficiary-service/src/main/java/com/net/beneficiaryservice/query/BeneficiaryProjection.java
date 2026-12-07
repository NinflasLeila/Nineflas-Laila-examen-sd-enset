package com.net.beneficiaryservice.query;




import com.net.beneficiaryservice.api.BeneficiaryCreatedEvent;
import com.net.beneficiaryservice.api.BeneficiaryUpdatedEvent;
import com.net.beneficiaryservice.api.GetAllBeneficiariesQuery;
import com.net.beneficiaryservice.api.GetBeneficiaryByIdQuery;
import org.axonframework.eventhandling.EventHandler;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
public class BeneficiaryProjection {

    private final BeneficiaryRepository repository;

    public BeneficiaryProjection(BeneficiaryRepository repository) {
        this.repository = repository;
    }

    @EventHandler
    public void on(BeneficiaryCreatedEvent e) {
        repository.save(new Beneficiary(e.id(), e.nom(), e.prenom(), e.rib(), e.type()));
    }

    @EventHandler
    public void on(BeneficiaryUpdatedEvent e) {
        repository.save(new Beneficiary(e.id(), e.nom(), e.prenom(), e.rib(), e.type()));
    }

    @QueryHandler
    public List<Beneficiary> handle(GetAllBeneficiariesQuery q) {
        return repository.findAll();
    }

    @QueryHandler
    public Beneficiary handle(GetBeneficiaryByIdQuery q) {
        return repository.findById(q.id()).orElse(null);
    }
}
