package br.com.wesley.tax.domain.engine;

import br.com.wesley.tax.domain.TaxContext;
import br.com.wesley.tax.domain.model.TaxRule;
import br.com.wesley.tax.domain.strategy.TaxCalculationStrategy;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class TaxEngine {

    public BigDecimal execute(
            TaxCalculationStrategy strategy,
            TaxContext context,
            TaxRule rule
    ) {

        return strategy.calculate(
                context,
                rule
        );

    }

}