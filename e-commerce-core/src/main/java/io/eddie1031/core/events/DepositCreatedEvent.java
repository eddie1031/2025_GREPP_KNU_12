package io.dnlwjtud.core.events;

public record DepositCreatedEvent(
        String accountCode,
        String depositCode
) {
}
