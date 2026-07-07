package br.com.wesley.tax.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record CalculateTaxRequest(

        @NotBlank(message = "Product name is required")
        String productName,

        @NotBlank(message = "Category is required")
        String category,

        @NotBlank(message = "State is required")
        String state,

        @NotNull(message = "Price is required")
        @Positive(message = "Price must be greater than zero")
        BigDecimal price

) {
}