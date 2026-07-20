package com.scotiabank.prueba.tecnica.controller;


import com.scotiabank.prueba.tecnica.dto.response.PetResponseDTO;
import com.scotiabank.prueba.tecnica.dto.response.PetResponsePostDTO;
import com.scotiabank.prueba.tecnica.service.IPetService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/pet")
public class PetController {

    private final IPetService service;

    public PetController(IPetService service) {
        this.service = service;
    }

    @GetMapping("/{id}")
    ResponseEntity<PetResponseDTO> getPet(@PathVariable Integer id){
        return ResponseEntity.ok(service.getPet(id));
    }

    @PostMapping
    ResponseEntity<PetResponsePostDTO> postPet(@RequestBody PetResponseDTO request)
    { return ResponseEntity.ok(service.posttPet(request));}
}
