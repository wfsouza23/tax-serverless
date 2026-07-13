package br.com.wesley.tax.domain.strategy;

import br.com.wesley.tax.domain.enums.TaxType;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

import br.com.wesley.tax.domain.model.TaxRule;

@Component
public class TaxStrategyResolver {

    private final Map<TaxType, TaxCalculationStrategy> strategies;

    public TaxStrategyResolver(List<TaxCalculationStrategy> strategyList) {

        this.strategies = strategyList.stream()
                .collect(Collectors.toMap(
                        TaxCalculationStrategy::getTaxType,
                        Function.identity()
                ));
    }

    public TaxCalculationStrategy resolve(TaxType type) {

        return Optional.ofNullable(strategies.get(type))
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "No strategy for " + type));
    }
}
