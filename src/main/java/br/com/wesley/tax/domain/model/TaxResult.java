package br.com.wesley.tax.domain.model;

import java.math.BigDecimal;
import java.util.List;

public record TaxResult(

        BigDecimal totalTax,

        BigDecimal totalAmount,

        List<TaxDetail> details

) {
}
