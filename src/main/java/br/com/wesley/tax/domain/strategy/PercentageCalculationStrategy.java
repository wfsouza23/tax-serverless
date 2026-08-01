package br.com.wesley.tax.domain.strategy;

import br.com.wesley.tax.domain.TaxContext;
import br.com.wesley.tax.domain.enums.CalculationType;
import br.com.wesley.tax.domain.model.TaxRule;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class PercentageCalculationStrategy
        implements TaxCalculationStrategy {

    @Override
    public boolean supports(
            CalculationType type) {

        return type == CalculationType.PERCENTAGE;

    }

    @Override
    public BigDecimal calculate(

            TaxContext context,

            TaxRule rule) {

        return context.price()

                .multiply(

                        rule.calculation()

                                .value()

                );

    }

}
