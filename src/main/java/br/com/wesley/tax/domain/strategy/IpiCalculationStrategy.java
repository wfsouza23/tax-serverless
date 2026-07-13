package br.com.wesley.tax.domain.strategy;

import br.com.wesley.tax.domain.TaxContext;
import br.com.wesley.tax.domain.enums.TaxType;
import br.com.wesley.tax.domain.model.TaxRule;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class IpiCalculationStrategy implements TaxCalculationStrategy {

    @Override
    public TaxType getTaxType() {
        return TaxType.IPI;
    }

    @Override
    public BigDecimal calculate(
            TaxContext context,
            TaxRule rule
    ) {

        return context.price()

                .multiply(rule.rate());

    }

}