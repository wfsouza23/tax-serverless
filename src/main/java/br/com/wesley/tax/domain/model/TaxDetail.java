package br.com.wesley.tax.domain.model;

import br.com.wesley.tax.domain.enums.TaxType;

import java.math.BigDecimal;

public record TaxDetail(

        TaxType taxType,

        BigDecimal rate,

        BigDecimal amount

) {
}