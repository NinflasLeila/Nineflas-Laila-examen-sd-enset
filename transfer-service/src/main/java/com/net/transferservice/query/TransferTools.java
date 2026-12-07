package com.net.transferservice.query;



import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
public class TransferTools {

    private final TransferRepository repository;

    public TransferTools(TransferRepository repository) {
        this.repository = repository;
    }

    @Tool(description = "Liste tous les virements avec leur état")
    public List<Transfer> listTransfers() {
        return repository.findAll();
    }

    @Tool(description = "Retourne un virement à partir de son identifiant")
    public Transfer getTransfer(String id) {
        return repository.findById(id).orElse(null);
    }
}