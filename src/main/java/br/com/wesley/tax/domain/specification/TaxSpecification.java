package br.com.wesley.tax.domain.specification;

import br.com.wesley.tax.domain.TaxContext;
import br.com.wesley.tax.domain.model.TaxRule;

public interface TaxSpecification {

    boolean isSatisfiedBy(
            TaxContext context,
            TaxRule rule
    );

}