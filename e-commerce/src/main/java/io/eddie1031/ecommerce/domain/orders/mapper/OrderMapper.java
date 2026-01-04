package io.dnlwjtud.ecommerce.domain.orders.mapper;

import io.dnlwjtud.ecommerce.domain.orders.model.dto.OrderDescription;
import io.dnlwjtud.ecommerce.domain.orders.model.dto.OrderItemDescription;
import io.dnlwjtud.ecommerce.domain.orders.model.entity.OrderItem;
import io.dnlwjtud.ecommerce.domain.orders.model.entity.Orders;

public class OrderMapper {

    public static OrderDescription toOrderDescription(Orders order) {
        return new OrderDescription(
                order.getCode(),
                order.getOrderState(),
                order.getOrderItems()
                        .stream()
                        .map(OrderMapper::toOrderItemDescription)
                        .toList(),
                order.getCreatedAt(),
                order.getTotalPrice()
        );
    }

    public static OrderItemDescription toOrderItemDescription(OrderItem orderItem) {
        return new OrderItemDescription(
                orderItem.getProductCode(),
                orderItem.getProductName(),
                orderItem.getProductPrice(),
                orderItem.getQuantity()
        );
    }

}
