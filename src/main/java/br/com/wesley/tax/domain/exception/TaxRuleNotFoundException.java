package br.com.wesley.tax.domain.exception;


public class TaxRuleNotFoundException extends RuntimeException {

    public TaxRuleNotFoundException(String message) {
        super(message);
    }

}
