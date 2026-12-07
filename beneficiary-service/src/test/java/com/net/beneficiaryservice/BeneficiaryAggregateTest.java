package com.net.beneficiaryservice;

import com.net.beneficiaryservice.api.*;
import com.net.beneficiaryservice.command.BeneficiaryAggregate;
import com.net.beneficiaryservice.enums.PersonType;
import org.axonframework.test.aggregate.AggregateTestFixture;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class BeneficiaryAggregateTest {

    private AggregateTestFixture<BeneficiaryAggregate> fixture;
    private static final String VALID_RIB = "123456789012345678901234";

    @BeforeEach
    void setUp() {
        fixture = new AggregateTestFixture<>(BeneficiaryAggregate.class);
    }

    @Test
    void shouldCreateBeneficiaryWithValidRib() {
        fixture.givenNoPriorActivity()
                .when(new CreateBeneficiaryCommand("b1", "Alami", "Sara", VALID_RIB, PersonType.PHYSIQUE))
                .expectEvents(new BeneficiaryCreatedEvent("b1", "Alami", "Sara", VALID_RIB, PersonType.PHYSIQUE));
    }

    @Test
    void shouldRejectInvalidRib() {
        fixture.givenNoPriorActivity()
                .when(new CreateBeneficiaryCommand("b1", "Alami", "Sara", "123", PersonType.PHYSIQUE))
                .expectException(IllegalArgumentException.class);
    }

    @Test
    void shouldUpdateBeneficiary() {
        fixture.given(new BeneficiaryCreatedEvent("b1", "Alami", "Sara", VALID_RIB, PersonType.PHYSIQUE))
                .when(new UpdateBeneficiaryCommand("b1", "Alami", "Salma", VALID_RIB, PersonType.PHYSIQUE))
                .expectEvents(new BeneficiaryUpdatedEvent("b1", "Alami", "Salma", VALID_RIB, PersonType.PHYSIQUE));
    }
}