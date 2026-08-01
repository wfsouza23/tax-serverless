package br.com.wesley.tax.domain.validation;

import br.com.wesley.tax.domain.TaxContext;
import br.com.wesley.tax.domain.model.TaxRule;
import org.springframework.stereotype.Component;

@Component
public class OriginStateValidator implements RuleValidator {

    @Override
    public ValidatorType type() {

        return ValidatorType.ORIGIN_STATE;

    }

    @Override
    public boolean validate(
            TaxContext context,
            TaxRule rule) {

        return rule.originState()
                .equals(context.originState());

    }

}