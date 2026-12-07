package com.net.beneficiaryservice.command;




import com.net.beneficiaryservice.api.CreateBeneficiaryCommand;
import com.net.beneficiaryservice.api.UpdateBeneficiaryCommand;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.web.bind.annotation.*;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/beneficiaries")
public class BeneficiaryCommandController {

    private final CommandGateway commandGateway;

    public BeneficiaryCommandController(CommandGateway commandGateway) {
        this.commandGateway = commandGateway;
    }

    @PostMapping
    public CompletableFuture<String> create(@RequestBody BeneficiaryRequest r) {
        return commandGateway.send(new CreateBeneficiaryCommand(
                UUID.randomUUID().toString(), r.nom(), r.prenom(), r.rib(), r.type()));
    }

    @PutMapping("/{id}")
    public CompletableFuture<Void> update(@PathVariable String id, @RequestBody BeneficiaryRequest r) {
        return commandGateway.send(new UpdateBeneficiaryCommand(
                id, r.nom(), r.prenom(), r.rib(), r.type()));
    }
}