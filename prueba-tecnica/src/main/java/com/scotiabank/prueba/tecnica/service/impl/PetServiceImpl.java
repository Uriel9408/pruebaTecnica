package com.scotiabank.prueba.tecnica.service.impl;

import com.scotiabank.prueba.tecnica.client.PetClient;
import com.scotiabank.prueba.tecnica.controller.mapper.PetMapper;
import com.scotiabank.prueba.tecnica.controller.mapper.PetPostMapper;
import com.scotiabank.prueba.tecnica.dto.client.PetClientDTO;
import com.scotiabank.prueba.tecnica.dto.response.PetResponseDTO;
import com.scotiabank.prueba.tecnica.dto.response.PetResponsePostDTO;
import com.scotiabank.prueba.tecnica.service.IPetService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

@Service
@Slf4j
public class PetServiceImpl implements IPetService {

    private final PetClient client;
    private final PetMapper mapper;
    private final ObjectMapper objectMapper;
    private final PetPostMapper postMapper;

    public PetServiceImpl(PetClient client, PetMapper mapper, ObjectMapper objectMapper, PetPostMapper postMapper) {
        this.client = client;
        this.mapper = mapper;
        this.objectMapper = objectMapper;
        this.postMapper = postMapper;
    }

    @Override
    public PetResponseDTO getPet(Integer id) {
        PetClientDTO petClient = client.consultarPorId(id);

        log.info(objectMapper.writeValueAsString(petClient));

        return mapper.toDto(petClient);
    }

    @Override
    public PetResponsePostDTO posttPet(PetResponseDTO request) {
        PetClientDTO petClient = client.guardarPet(request);
        log.info(objectMapper.writeValueAsString(petClient));

        return postMapper.toDto(petClient);
    }
}
