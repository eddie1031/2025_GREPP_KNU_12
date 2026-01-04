package io.dnlwjtud.ecommerce.domain.carts.model.dto;

import java.time.LocalDateTime;

public record CartItemDescription(
        String code,
        String productCode,
        String productName,
        Long productPrice,
        Integer quantity,
        LocalDateTime appendedAt
) {
}
