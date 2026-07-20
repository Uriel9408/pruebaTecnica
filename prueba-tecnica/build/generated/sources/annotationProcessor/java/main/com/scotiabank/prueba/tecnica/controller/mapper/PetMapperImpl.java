package com.scotiabank.prueba.tecnica.controller.mapper;

import com.scotiabank.prueba.tecnica.dto.client.CategoryCientDTO;
import com.scotiabank.prueba.tecnica.dto.client.PetClientDTO;
import com.scotiabank.prueba.tecnica.dto.client.TagClientDTO;
import com.scotiabank.prueba.tecnica.dto.response.PetResponseDTO;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-07-20T09:10:21-0500",
    comments = "version: 1.6.3, compiler: IncrementalProcessingEnvironment from gradle-language-java-8.14.3.jar, environment: Java 17.0.5 (Oracle Corporation)"
)
@Component
public class PetMapperImpl implements PetMapper {

    @Override
    public PetClientDTO toEntity(PetResponseDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Long id = null;
        String name = null;
        String status = null;

        if ( dto.id() != null ) {
            id = dto.id().longValue();
        }
        name = dto.name();
        status = dto.status();

        CategoryCientDTO category = null;
        List<String> photoUrls = null;
        List<TagClientDTO> tags = null;

        PetClientDTO petClientDTO = new PetClientDTO( id, category, name, photoUrls, tags, status );

        return petClientDTO;
    }

    @Override
    public PetResponseDTO toDto(PetClientDTO enity) {
        if ( enity == null ) {
            return null;
        }

        Integer id = null;
        String name = null;
        String status = null;

        if ( enity.id() != null ) {
            id = enity.id().intValue();
        }
        name = enity.name();
        status = enity.status();

        PetResponseDTO petResponseDTO = new PetResponseDTO( id, name, status );

        return petResponseDTO;
    }

    @Override
    public List<PetClientDTO> toEntity(List<PetResponseDTO> dtoList) {
        if ( dtoList == null ) {
            return null;
        }

        List<PetClientDTO> list = new ArrayList<PetClientDTO>( dtoList.size() );
        for ( PetResponseDTO petResponseDTO : dtoList ) {
            list.add( toEntity( petResponseDTO ) );
        }

        return list;
    }

    @Override
    public List<PetResponseDTO> toDto(List<PetClientDTO> entityList) {
        if ( entityList == null ) {
            return null;
        }

        List<PetResponseDTO> list = new ArrayList<PetResponseDTO>( entityList.size() );
        for ( PetClientDTO petClientDTO : entityList ) {
            list.add( toDto( petClientDTO ) );
        }

        return list;
    }
}
