package com.net.transferservice.command;

import com.net.transferservice.api.*;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.web.bind.annotation.*;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/transfers")
public class TransferCommandController {

    private final CommandGateway commandGateway;

    public TransferCommandController(CommandGateway commandGateway) {
        this.commandGateway = commandGateway;
    }

    @PostMapping
    public CompletableFuture<String> create(@RequestBody TransferRequest r) {
        return commandGateway.send(new CreateTransferCommand(UUID.randomUUID().toString(),
                r.beneficiaryId(), r.ribDebite(), r.montant(), r.description(), r.date(), r.type()));
    }

    @PutMapping("/{id}/execute")
    public CompletableFuture<Void> execute(@PathVariable String id) {
        return commandGateway.send(new ExecuteTransferCommand(id));
    }

    @PutMapping("/{id}/reject")
    public CompletableFuture<Void> reject(@PathVariable String id) {
        return commandGateway.send(new RejectTransferCommand(id));
    }

    @PutMapping("/{id}/cancel")
    public CompletableFuture<Void> cancel(@PathVariable String id) {
        return commandGateway.send(new CancelTransferCommand(id));
    }
}
