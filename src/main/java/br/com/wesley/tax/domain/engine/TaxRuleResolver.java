package br.com.wesley.tax.domain.engine;

import br.com.wesley.tax.domain.TaxContext;
import br.com.wesley.tax.domain.exception.TaxRuleNotFoundException;
import br.com.wesley.tax.domain.model.TaxRule;
import br.com.wesley.tax.domain.repository.TaxRuleRepository;
import org.springframework.stereotype.Component;

@Component
public class TaxRuleResolver {

    private final TaxRuleRepository repository;
    private final RuleMatcher matcher;

    public TaxRuleResolver(
            TaxRuleRepository repository,
            RuleMatcher matcher) {

        this.repository = repository;
        this.matcher = matcher;

    }

    public TaxRule resolve(
            TaxContext context) {

        return matcher.match(
                        context,
                        repository.findAll()
                )
                .orElseThrow(() ->
                        new TaxRuleNotFoundException(
                                "No tax rule found for request"
                        ));

    }

}