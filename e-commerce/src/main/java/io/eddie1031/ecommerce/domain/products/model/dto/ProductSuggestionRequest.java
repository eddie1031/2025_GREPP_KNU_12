package io.dnlwjtud.ecommerce.domain.products.model.dto;

public record ProductSuggestionRequest(
        String prefix,
        Integer limit
) {
}
