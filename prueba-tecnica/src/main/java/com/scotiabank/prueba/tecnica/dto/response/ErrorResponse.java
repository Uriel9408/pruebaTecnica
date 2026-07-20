package com.scotiabank.prueba.tecnica.dto.response;

public record ErrorResponse(
        int status,
        String message
) {
}
