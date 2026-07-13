package br.com.wesley.tax.domain.service;

import br.com.wesley.tax.domain.TaxContext;
import br.com.wesley.tax.domain.engine.RuleEvaluator;
import br.com.wesley.tax.domain.engine.TaxRuleResolver;
import br.com.wesley.tax.domain.model.TaxRule;
import br.com.wesley.tax.domain.strategy.TaxCalculationStrategy;
import br.com.wesley.tax.domain.strategy.TaxStrategyResolver;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class TaxCalculationService {

    private final TaxRuleResolver ruleResolver;
    private final TaxStrategyResolver strategyResolver;
    private final RuleEvaluator evaluator;

    public TaxCalculationService(
            TaxRuleResolver ruleResolver,
            TaxStrategyResolver strategyResolver,
            RuleEvaluator evaluator
    ) {
        this.ruleResolver = ruleResolver;
        this.strategyResolver = strategyResolver;
        this.evaluator = evaluator;
    }

    public BigDecimal calculate(TaxContext context) {

        TaxRule rule = ruleResolver.resolve(context);

        TaxCalculationStrategy strategy =
                strategyResolver.resolve(rule.taxType());

        return evaluator.execute(strategy, context, rule);
    }
}
