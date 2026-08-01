package br.com.wesley.tax.domain.model;

import br.com.wesley.tax.domain.enums.Category;
import br.com.wesley.tax.domain.enums.CustomerType;
import br.com.wesley.tax.domain.enums.State;
import br.com.wesley.tax.domain.enums.TaxType;

import java.math.BigDecimal;
import java.time.LocalDate;


public record TaxRule(

        RuleMetadata metadata,

        TaxType taxType,

        Category category,

        State originState,

        State destinationState,

        CustomerType customerType,

        BigDecimal minimumValue,

        BigDecimal maximumValue,

        LocalDate validFrom,

        LocalDate validTo,

        Calculation calculation

) {
}