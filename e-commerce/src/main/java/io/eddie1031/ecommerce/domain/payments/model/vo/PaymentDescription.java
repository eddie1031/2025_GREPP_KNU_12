package io.dnlwjtud.ecommerce.domain.payments.model.vo;

public record PaymentDescription(
        String orderCode,
        String paymentCode
) {
}
