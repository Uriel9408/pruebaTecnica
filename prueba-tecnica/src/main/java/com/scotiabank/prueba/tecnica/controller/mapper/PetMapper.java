package com.scotiabank.prueba.tecnica.controller.mapper;

import com.scotiabank.prueba.tecnica.client.PetClient;
import com.scotiabank.prueba.tecnica.dto.client.PetClientDTO;
import com.scotiabank.prueba.tecnica.dto.response.PetResponseDTO;
import com.scotiabank.prueba.tecnica.util.EntityMapper;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring",uses = {})
public interface PetMapper extends EntityMapper<PetResponseDTO, PetClientDTO> {
}
