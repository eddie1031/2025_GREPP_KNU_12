package io.dnlwjtud.base.model.web;

public record PageResponse<T>(
        int pageNum,
        int totalPages,
        int pageSize,
        boolean hasNext,
        T contents
) {
}
