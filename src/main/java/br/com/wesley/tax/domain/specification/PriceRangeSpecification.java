package br.com.wesley.tax.domain.specification;

import br.com.wesley.tax.domain.TaxContext;
import br.com.wesley.tax.domain.model.TaxRule;
import org.springframework.stereotype.Component;

@Component
public class PriceRangeSpecification implements TaxSpecification {

    @Override
    public boolean isSatisfiedBy(TaxContext context,
                                 TaxRule rule) {

        return context.price().compareTo(rule.minimumValue()) >= 0
                &&
                context.price().compareTo(rule.maximumValue()) <= 0;

    }
}