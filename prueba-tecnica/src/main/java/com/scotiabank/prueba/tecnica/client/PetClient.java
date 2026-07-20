package com.scotiabank.prueba.tecnica.client;

import com.scotiabank.prueba.tecnica.dto.client.PetClientDTO;
import com.scotiabank.prueba.tecnica.dto.response.PetResponseDTO;
import com.scotiabank.prueba.tecnica.exception.PetNotFoundException;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Component
public class PetClient {

    private final WebClient petClient;

    public PetClient(WebClient petClient) {
        this.petClient = petClient;
    }

    public PetClientDTO consultarPorId(Integer id) {

        return petClient
                .get()
                .uri("/pet/{id}", id)
                .retrieve()
                .onStatus(
                        status -> status.value() == 404,
                        response -> Mono.error(new PetNotFoundException("La mascota no existe"))
                )
                .bodyToMono(PetClientDTO.class).block();
    }

    public PetClientDTO guardarPet(PetResponseDTO request) {

        return petClient
                .post()
                .uri("/pet")
                .contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON)
                .bodyValue(request)
                .retrieve()
                .bodyToMono(PetClientDTO.class).block();
    }
}