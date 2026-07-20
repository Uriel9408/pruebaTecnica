package com.scotiabank.prueba.tecnica.service;

import com.scotiabank.prueba.tecnica.dto.response.PetResponseDTO;
import com.scotiabank.prueba.tecnica.dto.response.PetResponsePostDTO;

public interface IPetService {

    PetResponseDTO getPet(Integer id);
    PetResponsePostDTO posttPet(PetResponseDTO request);
}
