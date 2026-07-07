package br.com.wesley.tax.domain;

import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class ElectronicsTaxRule implements TaxRule {

    private static final BigDecimal RATE = new BigDecimal("0.18");

    @Override
    public BigDecimal calculate(BigDecimal price) {
        return price.multiply(RATE);
    }

    @Override
    public boolean supports(String category) {
        return "ELECTRONICS".equalsIgnoreCase(category);
    }
}