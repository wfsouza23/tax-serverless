package br.com.wesley.tax.domain.service;

import br.com.wesley.tax.domain.TaxContext;
import br.com.wesley.tax.domain.engine.TaxEngine;
import br.com.wesley.tax.domain.model.TaxResult;
import br.com.wesley.tax.domain.model.TaxRule;
import br.com.wesley.tax.domain.strategy.TaxCalculationStrategy;
import br.com.wesley.tax.domain.strategy.TaxStrategyResolver;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class TaxCalculationService {

    private final TaxEngine engine;

    private final TaxStrategyResolver strategyResolver;

    public TaxCalculationService(
            TaxEngine engine,
            TaxStrategyResolver strategyResolver) {

        this.engine = engine;
        this.strategyResolver = strategyResolver;

    }

    public TaxResult calculate(
            TaxContext context) {

        TaxRule rule =
                engine.resolve(context);

        TaxCalculationStrategy strategy =
                strategyResolver.resolve(rule);

        BigDecimal tax =
                strategy.calculate(
                        context,
                        rule
                );

        return new TaxResult(

                rule,

                context.price(),

                tax,

                context.price().add(tax)

        );

    }

}