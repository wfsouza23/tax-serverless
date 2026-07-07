package br.com.wesley.tax.controller;

import br.com.wesley.tax.dto.request.CalculateTaxRequest;
import br.com.wesley.tax.dto.response.CalculateTaxResponse;
import br.com.wesley.tax.service.TaxCalculationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/taxes")
@RequiredArgsConstructor
public class TaxController {

    private final TaxCalculationService taxCalculationService;

    @PostMapping("/calculate")
    @ResponseStatus(HttpStatus.OK)
    public CalculateTaxResponse calculate(
            @Valid
            @RequestBody CalculateTaxRequest request) {

        return taxCalculationService.calculate(request);
    }
}
