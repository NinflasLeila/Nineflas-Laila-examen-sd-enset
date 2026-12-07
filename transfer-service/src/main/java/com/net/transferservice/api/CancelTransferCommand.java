package com.net.transferservice.api;

import org.axonframework.modelling.command.TargetAggregateIdentifier;

public record CancelTransferCommand(@TargetAggregateIdentifier String id) {}
