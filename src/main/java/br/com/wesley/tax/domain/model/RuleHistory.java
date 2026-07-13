package br.com.wesley.tax.domain.model;

import java.time.LocalDateTime;
import java.util.UUID;

public record RuleHistory(

        UUID ruleId,

        Integer version,

        LocalDateTime createdAt,

        String author,

        String changeDescription

) {
}
