package br.com.wesley.tax.domain.strategy;

import br.com.wesley.tax.domain.TaxContext;
import br.com.wesley.tax.domain.enums.CalculationType;
import br.com.wesley.tax.domain.model.TaxRule;

import java.math.BigDecimal;

public interface TaxCalculationStrategy {

    boolean supports(CalculationType type);

    BigDecimal calculate(

            TaxContext context,

            TaxRule rule

    );

}