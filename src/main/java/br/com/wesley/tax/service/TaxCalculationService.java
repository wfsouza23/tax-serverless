package br.com.wesley.tax.service;

import br.com.wesley.tax.domain.TaxCalculator;
import br.com.wesley.tax.dto.request.CalculateTaxRequest;
import br.com.wesley.tax.dto.response.CalculateTaxResponse;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class TaxCalculationService {

    private final TaxCalculator calculator;

    public TaxCalculationService(TaxCalculator calculator) {
        this.calculator = calculator;
    }

    public CalculateTaxResponse calculate(CalculateTaxRequest request) {

        BigDecimal tax = calculator.calculate(
                request.category(),
                request.price());

        BigDecimal total = request.price().add(tax);

        return new CalculateTaxResponse(
                request.productName(),
                request.category(),
                request.state(),
                request.price(),
                tax,
                total
        );
    }
}