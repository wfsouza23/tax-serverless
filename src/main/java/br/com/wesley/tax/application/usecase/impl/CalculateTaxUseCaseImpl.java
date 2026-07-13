package br.com.wesley.tax.application.usecase.impl;

import br.com.wesley.tax.application.dto.request.CalculateTaxRequest;
import br.com.wesley.tax.application.dto.response.CalculateTaxResponse;
import br.com.wesley.tax.application.usecase.CalculateTaxUseCase;
import br.com.wesley.tax.domain.TaxContext;
import br.com.wesley.tax.domain.service.TaxCalculationService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class CalculateTaxUseCaseImpl implements CalculateTaxUseCase {

    private final TaxCalculationService calculationService;

    public CalculateTaxUseCaseImpl(
            TaxCalculationService calculationService) {

        this.calculationService = calculationService;

    }

    @Override
    public CalculateTaxResponse execute(
            CalculateTaxRequest request) {

        TaxContext context = new TaxContext(
                request.category(),
                request.originState(),
                request.destinationState(),
                request.price(),
                request.customerType(),
                request.operationDate()
        );

        BigDecimal tax = calculationService.calculate(context);

        return new CalculateTaxResponse(
                request.productName(),
                request.price(),
                tax,
                request.price().add(tax),
                request.operationDate()

        );

    }

}