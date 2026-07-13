package br.com.wesley.tax.domain.strategy;

import br.com.wesley.tax.domain.TaxContext;
import br.com.wesley.tax.domain.enums.TaxType;
import br.com.wesley.tax.domain.model.TaxRule;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class IcmsCalculationStrategy implements TaxCalculationStrategy {

    @Override
    public TaxType getTaxType() {
        return TaxType.ICMS;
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
