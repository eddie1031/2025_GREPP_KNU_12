package io.dnlwjtud.base.model.web;

public record BaseResponse<T>(
        T data,
        String message
) {
}
