package io.dnlwjtud.ecommerce.domain.payments.api;

import io.dnlwjtud.base.model.web.BaseResponse;
import io.dnlwjtud.ecommerce.domain.payments.mapper.PaymentMapper;
import io.dnlwjtud.ecommerce.domain.payments.model.dto.PaymentRequest;
import io.dnlwjtud.ecommerce.domain.payments.model.entity.Payment;
import io.dnlwjtud.ecommerce.domain.payments.model.vo.DepositPaymentRequest;
import io.dnlwjtud.ecommerce.domain.payments.model.vo.PaymentConfirmRequest;
import io.dnlwjtud.ecommerce.domain.payments.model.vo.PaymentDescription;
import io.dnlwjtud.ecommerce.domain.payments.model.vo.PaymentType;
import io.dnlwjtud.ecommerce.domain.payments.service.PaymentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;


@RestController
@RequiredArgsConstructor
@RequestMapping("/payments")
public class PaymentApiController {

    private final PaymentService paymentService;

    @PostMapping("/process")
    public BaseResponse<PaymentDescription> processPayment(
            @RequestHeader("X-CODE") String accountCode,
            @RequestBody @Valid PaymentConfirmRequest request
    ) {

        Payment payment = paymentService.process(accountCode, request);

        return new BaseResponse<>(
                PaymentMapper.toDescription(payment),
                "결제를 성공적으로 처리하였습니다."
        );

    }

    @PostMapping("/toss")
    public BaseResponse<PaymentDescription> tossPayment(
            @RequestHeader("X-CODE") String accountCode,
            @RequestBody @Valid PaymentConfirmRequest request
    ) {

        Payment payment = paymentService.pay(
                new PaymentRequest(accountCode, PaymentType.TOSS_PAYMENT, request.paymentKey(), request.orderCode(), request.amount())
        );

        return new BaseResponse<>(
                PaymentMapper.toDescription(payment),
                "결제를 성공적으로 처리하였습니다."
        );
    }

    @PostMapping("/deposit")
    public BaseResponse<PaymentDescription> depositPayment(
            @RequestHeader("X-CODE") String accountCode,
            @RequestBody @Valid DepositPaymentRequest request
    ) {

        Payment payment = paymentService.pay(
                new PaymentRequest(accountCode, PaymentType.DEPOSIT, null, request.orderCode(), request.amount())
        );

        return new BaseResponse<>(
                PaymentMapper.toDescription(payment),
                "결제를 성공적으로 처리하였습니다."
        );

    }


}
