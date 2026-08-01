package br.com.wesley.tax.domain.repository;

import br.com.wesley.tax.domain.model.TaxRule;

import java.util.List;

public interface TaxRuleRepository {

    List<TaxRule> findAll();

}