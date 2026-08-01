package br.com.wesley.tax.domain.validation;

import br.com.wesley.tax.domain.TaxContext;
import br.com.wesley.tax.domain.model.TaxRule;
import org.springframework.stereotype.Component;

@Component
public class ValueRangeValidator
        implements RuleValidator {

    @Override
    public ValidatorType type() {

        return ValidatorType.VALUE_RANGE;

    }

    @Override
    public boolean validate(
            TaxContext context,
            TaxRule rule) {

        return context.price()
                .compareTo(rule.minimumValue()) >= 0

                &&

                context.price()
                        .compareTo(rule.maximumValue()) <= 0;

    }

}