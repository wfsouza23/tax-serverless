package br.com.wesley.tax.dto.response;

import java.math.BigDecimal;

public record CalculateTaxResponse(

        String productName,
        String category,
        String state,
        BigDecimal price,
        BigDecimal tax,
        BigDecimal total
) {}