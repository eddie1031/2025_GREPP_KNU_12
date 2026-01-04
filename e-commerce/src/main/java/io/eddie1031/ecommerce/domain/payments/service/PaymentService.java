package io.dnlwjtud.ecommerce.domain.payments.service;

import io.dnlwjtud.ecommerce.domain.payments.model.dto.PaymentRequest;
import io.dnlwjtud.ecommerce.domain.payments.model.entity.Payment;
import io.dnlwjtud.ecommerce.domain.payments.model.vo.PaymentConfirmRequest;

public interface PaymentService {

    Payment process(String accountCode, PaymentConfirmRequest request);

    Payment pay(PaymentRequest request);

    Payment refund(String accountCode, PaymentRequest request);

    Payment confirmPayment(PaymentRequest request) throws Exception;

}
