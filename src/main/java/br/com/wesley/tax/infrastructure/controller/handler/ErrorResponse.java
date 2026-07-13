package br.com.wesley.tax.infrastructure.controller.handler;

public record ErrorResponse(
        int status,
        String message
) {
}