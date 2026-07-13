package br.com.wesley.tax.domain.specification;

import br.com.wesley.tax.domain.TaxContext;
import br.com.wesley.tax.domain.model.TaxRule;
import org.springframework.stereotype.Component;

@Component
public class ValiditySpecification implements TaxSpecification {

    @Override
    public boolean isSatisfiedBy(
            TaxContext context,
            TaxRule rule) {

        return !context.operationDate()
                .isBefore(rule.validFrom())
                &&
                !context.operationDate()
                        .isAfter(rule.validTo());

    }
}
