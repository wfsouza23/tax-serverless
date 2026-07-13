package br.com.wesley.tax.domain;

import br.com.wesley.tax.domain.enums.Category;
import br.com.wesley.tax.domain.enums.CustomerType;
import br.com.wesley.tax.domain.enums.State;

import java.math.BigDecimal;
import java.time.LocalDate;

public record TaxContext(

        Category category,

        State originState,

        State destinationState,

        BigDecimal price,

        CustomerType customerType,

        LocalDate operationDate

) {
}