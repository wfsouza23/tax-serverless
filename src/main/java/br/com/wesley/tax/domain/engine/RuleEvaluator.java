package br.com.wesley.tax.domain.engine;

import br.com.wesley.tax.domain.TaxContext;
import br.com.wesley.tax.domain.model.TaxRule;
import br.com.wesley.tax.domain.validation.RuleValidator;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class RuleEvaluator {

    private final List<RuleValidator> validators;

    public RuleEvaluator(
            List<RuleValidator> validators) {
        this.validators = validators;
    }

    public boolean evaluate(
            TaxContext context,
            TaxRule rule
    ) {
        return validators.stream()
                .filter(
                        validator ->
                                rule.metadata()
                                        .enabledValidators()
                                        .contains(
                                                validator.type()
                                        )
                )
                .allMatch(
                        validator ->
                                validator.validate(
                                        context,
                                        rule
                                )
                );
    }
}