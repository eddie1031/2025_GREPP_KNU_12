package io.dnlwjtud.core.events;

public record CartCreatedEvent(
        String accountCode,
        String cartCode
) {
}
