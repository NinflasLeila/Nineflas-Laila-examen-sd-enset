package com.net.transferservice.query;

import com.net.transferservice.api.*;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/transfers")
public class TransferQueryController {

    private final QueryGateway queryGateway;

    public TransferQueryController(QueryGateway queryGateway) {
        this.queryGateway = queryGateway;
    }

    @GetMapping
    public CompletableFuture<List<Transfer>> all() {
        return queryGateway.query(new GetAllTransfersQuery(),
                ResponseTypes.multipleInstancesOf(Transfer.class));
    }

    @GetMapping("/{id}")
    public CompletableFuture<Transfer> byId(@PathVariable String id) {
        return queryGateway.query(new GetTransferByIdQuery(id),
                ResponseTypes.instanceOf(Transfer.class));
    }
}
