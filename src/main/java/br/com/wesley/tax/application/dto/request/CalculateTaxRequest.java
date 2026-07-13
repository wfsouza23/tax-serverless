package br.com.wesley.tax.application.dto.request;

import br.com.wesley.tax.domain.enums.Category;
import br.com.wesley.tax.domain.enums.CustomerType;
import br.com.wesley.tax.domain.enums.State;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.time.LocalDate;

public record CalculateTaxRequest(

        @NotBlank
        String productName,

        @NotNull
        Category category,

        @NotNull
        State originState,

        @NotNull
        State destinationState,

        @NotNull
        @Positive
        BigDecimal price,

        @NotNull
        CustomerType customerType,

        @NotNull
        LocalDate operationDate

) {
}