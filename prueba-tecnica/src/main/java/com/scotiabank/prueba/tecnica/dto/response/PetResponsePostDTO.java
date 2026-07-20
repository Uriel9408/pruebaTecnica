package com.scotiabank.prueba.tecnica.dto.response;

import java.time.LocalDateTime;
import java.util.UUID;

public record PetResponsePostDTO(
        UUID transactionId,
        LocalDateTime dateCreated,
        String status,
        String name
) {

}
