package br.com.wesley.tax.config;

import br.com.wesley.tax.domain.enums.Category;
import br.com.wesley.tax.domain.enums.CustomerType;
import br.com.wesley.tax.domain.enums.State;
import br.com.wesley.tax.domain.enums.TaxType;
import br.com.wesley.tax.domain.validation.ValidatorType;
import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Component
@ConfigurationProperties(prefix = "tax")
public class TaxConfiguration {


    private List<Rule> rules = new ArrayList<>();

    @Getter
    @Setter
    public static class Rule {

        /**
         * Identificação da regra
         */
        private String id;

        private String description;

        /**
         * Versão da regra
         */
        private String version;

        private boolean active;

        /**
         * Tipo de imposto
         */
        private TaxType taxType;

        /**
         * Categoria do produto
         */
        private Category category;

        /**
         * Estado de origem
         */
        private State originState;

        /**
         * Estado de destino
         */
        private State destinationState;

        /**
         * Tipo do cliente
         */
        private CustomerType customerType;

        /**
         * Valor mínimo
         */
        private BigDecimal minimumValue;

        /**
         * Valor máximo
         */
        private BigDecimal maximumValue;

        /**
         * Vigência inicial
         */
        private LocalDate validFrom;

        /**
         * Vigência final
         */
        private LocalDate validTo;

        /**
         * Alíquota
         */
        private BigDecimal rate;

        private List<ValidatorType> enabledValidators;

    }

}