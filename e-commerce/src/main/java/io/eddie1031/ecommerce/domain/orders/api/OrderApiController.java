package io.dnlwjtud.ecommerce.domain.orders.api;

import io.dnlwjtud.base.model.web.BaseResponse;
import io.dnlwjtud.ecommerce.domain.orders.mapper.OrderMapper;
import io.dnlwjtud.ecommerce.domain.orders.model.dto.OrderDescription;
import io.dnlwjtud.ecommerce.domain.orders.model.entity.Orders;
import io.dnlwjtud.ecommerce.domain.orders.model.vo.CreateOrderRequest;
import io.dnlwjtud.ecommerce.domain.orders.service.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/orders")
public class OrderApiController {

    private final OrderService orderService;

    @PostMapping
    public BaseResponse<OrderDescription> create(
            @RequestHeader("X-CODE") String accountCode,
            @RequestBody @Valid CreateOrderRequest request
    ) {

        Orders order = orderService.createOrder(accountCode, request);

        return new BaseResponse<>(
                OrderMapper.toOrderDescription(order),
                "성공적으로 주문되었습니다."
        );

    }

    @GetMapping("/{orderCode}")
    public BaseResponse<OrderDescription> getDescription(
            @RequestHeader("X-CODE") String accountCode,
            @PathVariable String orderCode
    ) {

        Orders order = orderService.getOrder(accountCode, orderCode);

        return new BaseResponse<>(
                OrderMapper.toOrderDescription(order),
                "주문이 성공적으로 조회되었습니다."
        );

    }


}
