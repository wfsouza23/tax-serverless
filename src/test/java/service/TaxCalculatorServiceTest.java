package service;

import br.com.wesley.tax.dto.request.CalculateTaxRequest;
import br.com.wesley.tax.dto.response.CalculateTaxResponse;
import br.com.wesley.tax.service.TaxCalculationService;
import lombok.AllArgsConstructor;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

@AllArgsConstructor
public class TaxCalculatorServiceTest {

    @Autowired
    private final TaxCalculationService service;

    @Test
    void shouldReturnSuccessResponse() {

        CalculateTaxRequest request =
                new CalculateTaxRequest(
                        "Notebook",
                        "ELECTRONICS",
                        "SP",
                        BigDecimal.valueOf(5000)
                );

        CalculateTaxResponse response =
                service.calculate(request);

        assertEquals("Notebook", response.productName());
    }
}
