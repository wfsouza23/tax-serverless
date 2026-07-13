package br.com.wesley.tax.application.dto.response;

import java.math.BigDecimal;
import java.time.LocalDate;

public record CalculateTaxResponse(

        String productName,

        BigDecimal price,

        BigDecimal tax,

        BigDecimal total,

        LocalDate operationDate

) {
}