package com.scotiabank.prueba.tecnica.controller.mapper;

import com.scotiabank.prueba.tecnica.dto.client.CategoryCientDTO;
import com.scotiabank.prueba.tecnica.dto.client.PetClientDTO;
import com.scotiabank.prueba.tecnica.dto.client.TagClientDTO;
import com.scotiabank.prueba.tecnica.dto.response.PetResponsePostDTO;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-07-20T13:24:51-0500",
    comments = "version: 1.6.3, compiler: IncrementalProcessingEnvironment from gradle-language-java-8.14.3.jar, environment: Java 17.0.5 (Oracle Corporation)"
)
@Component
public class PetPostMapperImpl implements PetPostMapper {

    @Override
    public PetClientDTO toEntity(PetResponsePostDTO dto) {
        if ( dto == null ) {
            return null;
        }

        String name = null;
        String status = null;

        name = dto.name();
        status = dto.status();

        Long id = null;
        CategoryCientDTO category = null;
        List<String> photoUrls = null;
        List<TagClientDTO> tags = null;

        PetClientDTO petClientDTO = new PetClientDTO( id, category, name, photoUrls, tags, status );

        return petClientDTO;
    }

    @Override
    public List<PetClientDTO> toEntity(List<PetResponsePostDTO> dtoList) {
        if ( dtoList == null ) {
            return null;
        }

        List<PetClientDTO> list = new ArrayList<PetClientDTO>( dtoList.size() );
        for ( PetResponsePostDTO petResponsePostDTO : dtoList ) {
            list.add( toEntity( petResponsePostDTO ) );
        }

        return list;
    }

    @Override
    public List<PetResponsePostDTO> toDto(List<PetClientDTO> entityList) {
        if ( entityList == null ) {
            return null;
        }

        List<PetResponsePostDTO> list = new ArrayList<PetResponsePostDTO>( entityList.size() );
        for ( PetClientDTO petClientDTO : entityList ) {
            list.add( toDto( petClientDTO ) );
        }

        return list;
    }

    @Override
    public PetResponsePostDTO toDto(PetClientDTO petClientDTO) {
        if ( petClientDTO == null ) {
            return null;
        }

        String status = null;
        String name = null;

        status = petClientDTO.status();
        name = petClientDTO.name();

        UUID transactionId = java.util.UUID.randomUUID();
        LocalDateTime dateCreated = java.time.LocalDateTime.now();

        PetResponsePostDTO petResponsePostDTO = new PetResponsePostDTO( transactionId, dateCreated, status, name );

        return petResponsePostDTO;
    }
}
