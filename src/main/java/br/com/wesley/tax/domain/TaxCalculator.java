package br.com.wesley.tax.domain;

import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;

@Component
public class TaxCalculator {

    private final List<TaxRule> rules;

    public TaxCalculator(List<TaxRule> rules) {
        this.rules = rules;
    }

    public BigDecimal calculate(String category, BigDecimal price) {

        return rules.stream()
                .filter(rule -> rule.supports(category))
                .findFirst()
                .orElseThrow(() ->
                        new IllegalArgumentException("Category not supported"))
                .calculate(price);
    }
}