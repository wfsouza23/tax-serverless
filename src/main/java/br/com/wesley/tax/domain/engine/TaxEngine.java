package br.com.wesley.tax.domain.engine;

import br.com.wesley.tax.domain.TaxContext;
import br.com.wesley.tax.domain.model.TaxRule;
import org.springframework.stereotype.Service;

@Service
public class TaxEngine {

    private final TaxRuleResolver resolver;

    public TaxEngine(
            TaxRuleResolver resolver) {

        this.resolver = resolver;

    }

    public TaxRule resolve(
            TaxContext context) {

        return resolver.resolve(context);

    }

}