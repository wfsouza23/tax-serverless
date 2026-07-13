package br.com.wesley.tax.application.dto.response;

import java.time.LocalDateTime;
import java.util.List;

public record ValidationErrorResponse(

        LocalDateTime timestamp,

        Integer status,

        List<String> errors

) {
}