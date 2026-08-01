package br.com.wesley.tax.domain.engine;

import br.com.wesley.tax.domain.TaxContext;
import br.com.wesley.tax.domain.model.TaxRule;
import org.springframework.stereotype.Component;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

@Component
public class RuleMatcher {

    private final RuleEvaluator evaluator;

    public RuleMatcher(RuleEvaluator evaluator) {
        this.evaluator = evaluator;
    }

    public Optional<TaxRule> match(
            TaxContext context,
            List<TaxRule> rules) {

        return rules.stream()
                .filter(rule ->
                        evaluator.evaluate(context, rule))
                .sorted(
                        Comparator.comparing(
                                (TaxRule rule) -> rule.metadata().priority()
                        ).reversed()
                )
                .findFirst();

    }

}