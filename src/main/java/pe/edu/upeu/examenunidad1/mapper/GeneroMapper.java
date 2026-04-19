package pe.edu.upeu.examenunidad1.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import pe.edu.upeu.examenunidad1.domain.Genero;
import pe.edu.upeu.examenunidad1.dto.genero.GeneroRequestDTO;
import pe.edu.upeu.examenunidad1.dto.genero.GeneroResponseDTO;

@Mapper(componentModel = "spring")
public interface GeneroMapper {

    GeneroResponseDTO toResponse(Genero entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "peliculaGeneros", ignore = true)
    Genero toEntity(GeneroRequestDTO dto);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "peliculaGeneros", ignore = true)
    void updateEntity(GeneroRequestDTO dto, @MappingTarget Genero entity);
}
