package br.com.wesley.tax.domain.strategy;

import br.com.wesley.tax.domain.TaxContext;
import br.com.wesley.tax.domain.enums.TaxType;
import br.com.wesley.tax.domain.model.TaxRule;

import java.math.BigDecimal;

public interface TaxCalculationStrategy {

    TaxType getTaxType();

    BigDecimal calculate(
            TaxContext context,
            TaxRule rule
    );
}