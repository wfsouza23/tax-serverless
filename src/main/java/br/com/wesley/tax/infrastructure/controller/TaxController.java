package br.com.wesley.tax.infrastructure.controller;

import br.com.wesley.tax.application.dto.request.CalculateTaxRequest;
import br.com.wesley.tax.application.dto.response.CalculateTaxResponse;
import br.com.wesley.tax.application.usecase.CalculateTaxUseCase;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/taxes")
@RequiredArgsConstructor
public class TaxController {

    private final CalculateTaxUseCase calculateTaxUseCase;

    @PostMapping
    public ResponseEntity<CalculateTaxResponse> calculate(
            @Valid @RequestBody CalculateTaxRequest request) {

        return ResponseEntity.ok(
                calculateTaxUseCase.execute(request)
        );
    }
}
