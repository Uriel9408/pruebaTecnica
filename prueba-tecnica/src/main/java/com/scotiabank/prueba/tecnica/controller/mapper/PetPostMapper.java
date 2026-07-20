package com.scotiabank.prueba.tecnica.controller.mapper;

import com.scotiabank.prueba.tecnica.dto.client.PetClientDTO;
import com.scotiabank.prueba.tecnica.dto.response.PetResponseDTO;
import com.scotiabank.prueba.tecnica.dto.response.PetResponsePostDTO;
import com.scotiabank.prueba.tecnica.util.EntityMapper;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring",uses = {})
public interface PetPostMapper extends EntityMapper<PetResponsePostDTO, PetClientDTO> {

    @Mapping(
            target = "transactionId",
            expression = "java(java.util.UUID.randomUUID())"
    )
    @Mapping(
            target = "dateCreated",
            expression = "java(java.time.LocalDateTime.now())"
    )
    PetResponsePostDTO toDto(PetClientDTO petClientDTO);
}
