package io.dnlwjtud.ecommerce.domain.payments.model.vo;

public record TossPaymentsRequest(
        String paymentKey,
        String orderId,
        String amount
) {
}
