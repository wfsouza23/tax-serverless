package br.com.wesley.tax.infrastructure.repository;

import br.com.wesley.tax.config.TaxConfiguration;
import br.com.wesley.tax.domain.enums.Category;
import br.com.wesley.tax.domain.enums.State;
import br.com.wesley.tax.domain.model.RuleMetadata;
import br.com.wesley.tax.domain.model.TaxRule;
import br.com.wesley.tax.domain.repository.TaxRuleRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class YamlTaxRuleRepository implements TaxRuleRepository {

    private final TaxConfiguration configuration;

    public YamlTaxRuleRepository(TaxConfiguration configuration) {
        this.configuration = configuration;
    }

    @Override
    public Optional<TaxRule> findByCategoryAndState(
            Category category,
            State state) {

        return configuration.getRules()
                .stream()
                .filter(rule ->
                        rule.isActive()
                                && rule.getCategory() == category
                                && rule.getOriginState() == state
                )
                .findFirst()
                .map(this::toDomain);
    }

    @Override
    public List<TaxRule> findAll() {

        return configuration.getRules()
                .stream()
                .filter(TaxConfiguration.Rule::isActive)
                .map(this::toDomain)
                .toList();
    }

    private TaxRule toDomain(TaxConfiguration.Rule rule) {

        return new TaxRule(

                new RuleMetadata(
                        rule.getId(),
                        rule.getDescription(),
                        rule.getVersion(),
                        rule.isActive(),
                        1
                ),
                rule.getTaxType(),
                rule.getCategory(),
                rule.getOriginState(),
                rule.getDestinationState(),
                rule.getCustomerType(),
                rule.getMinimumValue(),
                rule.getMaximumValue(),
                rule.getValidFrom(),
                rule.getValidTo(),
                rule.getRate()
        );
    }
}