package br.com.wesley.tax.domain.model;

import br.com.wesley.tax.domain.validation.ValidatorType;

import java.util.List;

public record RuleMetadata(

        String id,

        String description,

        String version,

        boolean active,

        int priority,

        List<ValidatorType> enabledValidators


) {
}