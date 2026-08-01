package br.com.wesley.tax.domain.validation;

import br.com.wesley.tax.domain.TaxContext;
import br.com.wesley.tax.domain.model.TaxRule;

public interface RuleValidator {

    ValidatorType type();

    boolean validate(
            TaxContext context,
            TaxRule rule);

}