package com.net.beneficiaryservice.query;





import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
public class BeneficiaryTools {

    private final BeneficiaryRepository repository;

    public BeneficiaryTools(BeneficiaryRepository repository) {
        this.repository = repository;
    }

    @Tool(description = "Liste tous les bénéficiaires")
    public List<Beneficiary> listBeneficiaries() {
        return repository.findAll();
    }

    @Tool(description = "Retourne un bénéficiaire à partir de son identifiant")
    public Beneficiary getBeneficiary(String id) {
        return repository.findById(id).orElse(null);
    }
}
