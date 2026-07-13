package br.com.wesley.tax.domain.repository;

import br.com.wesley.tax.domain.enums.Category;
import br.com.wesley.tax.domain.enums.State;
import br.com.wesley.tax.domain.model.TaxRule;

import java.util.List;
import java.util.Optional;

public interface TaxRuleRepository {

    Optional<TaxRule> findByCategoryAndState(
            Category category,
            State state
    );

    List<TaxRule> findAll();

}