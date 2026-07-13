package br.com.wesley.tax.application.usecase;

import br.com.wesley.tax.application.dto.request.CalculateTaxRequest;
import br.com.wesley.tax.application.dto.response.CalculateTaxResponse;

public interface CalculateTaxUseCase {

    CalculateTaxResponse execute(CalculateTaxRequest request);

}