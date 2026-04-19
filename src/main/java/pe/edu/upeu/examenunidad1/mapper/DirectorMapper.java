package pe.edu.upeu.examenunidad1.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import pe.edu.upeu.examenunidad1.domain.Director;
import pe.edu.upeu.examenunidad1.dto.director.DirectorRequestDTO;
import pe.edu.upeu.examenunidad1.dto.director.DirectorResponseDTO;

@Mapper(componentModel = "spring")
public interface DirectorMapper {

    DirectorResponseDTO toResponse(Director entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "peliculas", ignore = true)
    Director toEntity(DirectorRequestDTO dto);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "peliculas", ignore = true)
    void updateEntity(DirectorRequestDTO dto, @MappingTarget Director entity);
}
