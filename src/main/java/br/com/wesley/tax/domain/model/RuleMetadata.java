package br.com.wesley.tax.domain.model;

public record RuleMetadata(

        String id,

        String description,

        String version,

        boolean active,

        int priority

) {
}