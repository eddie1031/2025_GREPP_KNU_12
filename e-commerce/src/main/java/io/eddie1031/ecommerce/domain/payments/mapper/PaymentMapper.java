package io.dnlwjtud.ecommerce.domain.payments.mapper;

import io.dnlwjtud.ecommerce.domain.payments.model.entity.Payment;
import io.dnlwjtud.ecommerce.domain.payments.model.vo.PaymentDescription;

public class PaymentMapper {

    public static PaymentDescription toDescription(Payment payment) {
        return new PaymentDescription(
                payment.getOrderCode(),
                payment.getCode()
        );
    }

}
