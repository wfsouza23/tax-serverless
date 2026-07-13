package br.com.wesley.tax.domain.specification;

import br.com.wesley.tax.domain.TaxContext;
import br.com.wesley.tax.domain.model.TaxRule;
import org.springframework.stereotype.Component;

@Component
public class CategorySpecification implements TaxSpecification {

    @Override
    public boolean isSatisfiedBy(
            TaxContext context,
            TaxRule rule
    ) {

        return rule.category()
                .equals(context.category());

    }

}