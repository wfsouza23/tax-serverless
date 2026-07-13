package br.com.wesley.tax.domain.engine;

import br.com.wesley.tax.domain.TaxContext;
import br.com.wesley.tax.domain.model.TaxRule;
import br.com.wesley.tax.domain.specification.TaxSpecification;
import br.com.wesley.tax.domain.strategy.TaxCalculationStrategy;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;

@Component
public class RuleEvaluator {

    private final List<TaxSpecification> specifications;

    public RuleEvaluator(
            List<TaxSpecification> specifications
    ) {
        this.specifications = specifications;
    }

    public boolean evaluate(
            TaxContext context,
            TaxRule rule
    ) {
        return specifications
                .stream()
                .allMatch(specification ->
                        specification.isSatisfiedBy(
                                context,
                                rule
                        )
                );
    }

    public BigDecimal execute(
            TaxCalculationStrategy strategy,
            TaxContext context,
            TaxRule rule
    ) {
        return strategy.calculate(context, rule);
    }

}