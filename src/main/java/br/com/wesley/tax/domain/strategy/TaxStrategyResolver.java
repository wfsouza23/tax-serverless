package br.com.wesley.tax.domain.strategy;

import br.com.wesley.tax.domain.enums.CalculationType;
import br.com.wesley.tax.domain.model.TaxRule;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class TaxStrategyResolver {

    private final List<TaxCalculationStrategy> strategies;

    public TaxStrategyResolver(
            List<TaxCalculationStrategy> strategies) {

        this.strategies = strategies;

    }

    public TaxCalculationStrategy resolve(
            TaxRule rule) {

        CalculationType type =
                rule.calculation().type();

        return strategies.stream()

                .filter(strategy ->
                        strategy.supports(type))

                .findFirst()

                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "No strategy found for calculation type "
                                        + type));

    }

}