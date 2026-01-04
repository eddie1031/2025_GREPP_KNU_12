package io.dnlwjtud.ecommerce.domain.orders.model.vo;

import java.util.List;

public record CreateOrderRequest(
        List<String> cartItemCodes
) {
}
