package br.com.wesley.tax.domain;

import java.math.BigDecimal;

public interface TaxRule {

    BigDecimal calculate(BigDecimal price);

    boolean supports(String category);

}