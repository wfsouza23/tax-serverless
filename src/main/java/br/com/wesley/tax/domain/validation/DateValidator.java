package br.com.wesley.tax.domain.validation;

import br.com.wesley.tax.domain.TaxContext;
import br.com.wesley.tax.domain.model.TaxRule;
import org.springframework.stereotype.Component;

@Component
public class DateValidator
        implements RuleValidator {

    @Override
    public ValidatorType type() {

        return ValidatorType.DATE;

    }

    @Override
    public boolean validate(
            TaxContext context,
            TaxRule rule) {

        return !context.operationDate()
                .isBefore(rule.validFrom())

                &&

                !context.operationDate()
                        .isAfter(rule.validTo());

    }

}