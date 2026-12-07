package com.net.transferservice.api;

import org.axonframework.modelling.command.TargetAggregateIdentifier;

public record ExecuteTransferCommand(@TargetAggregateIdentifier String id) {}
