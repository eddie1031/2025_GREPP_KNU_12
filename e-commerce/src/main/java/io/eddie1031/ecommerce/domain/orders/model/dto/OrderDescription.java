package io.dnlwjtud.ecommerce.domain.orders.model.dto;

import io.dnlwjtud.ecommerce.domain.orders.model.vo.OrderState;

import java.time.LocalDateTime;
import java.util.List;

public record OrderDescription(
        String orderCode,
        OrderState orderStatus,
        List<OrderItemDescription> orderItems,
        LocalDateTime orderedAt,
        Long totalPrice
) {
}
