package com.scotiabank.prueba.tecnica.dto.client;

import java.util.List;

public record PetClientDTO(
        Long id,
        CategoryCientDTO category,
        String name,
        List<String> photoUrls,
        List<TagClientDTO> tags,
        String status

) {
}
