package br.com.wesley.tax.domain.model;

import br.com.wesley.tax.domain.enums.CalculationType;

import java.math.BigDecimal;
import java.util.Map;

public record Calculation(

        CalculationType type,

        BigDecimal value,

        String formula,

        Map<String, String> parameters

) {
}
