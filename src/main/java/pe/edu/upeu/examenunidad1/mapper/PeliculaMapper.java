package pe.edu.upeu.examenunidad1.mapper;

import java.util.List;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.Named;
import org.mapstruct.ReportingPolicy;
import pe.edu.upeu.examenunidad1.domain.Pelicula;
import pe.edu.upeu.examenunidad1.domain.PeliculaGenero;
import pe.edu.upeu.examenunidad1.dto.pelicula.PeliculaConGenerosRequestDTO;
import pe.edu.upeu.examenunidad1.dto.pelicula.PeliculaConGenerosResponseDTO;
import pe.edu.upeu.examenunidad1.dto.pelicula.PeliculaRequestDTO;
import pe.edu.upeu.examenunidad1.dto.pelicula.PeliculaResponseDTO;

@Mapper(componentModel = "spring")
public interface PeliculaMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "director", ignore = true)
    @Mapping(target = "peliculaGeneros", ignore = true)
    Pelicula toEntity(PeliculaRequestDTO dto);

    @BeanMapping(unmappedSourcePolicy = ReportingPolicy.IGNORE)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "director", ignore = true)
    @Mapping(target = "peliculaGeneros", ignore = true)
    Pelicula toEntity(PeliculaConGenerosRequestDTO dto);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "director", ignore = true)
    @Mapping(target = "peliculaGeneros", ignore = true)
    void updateEntity(PeliculaRequestDTO dto, @MappingTarget Pelicula entity);

    @Mapping(target = "directorNombre", source = "director.nombre")
    @Mapping(target = "generos", source = "peliculaGeneros", qualifiedByName = "nombresGeneros")
    PeliculaResponseDTO toResponse(Pelicula entity);

    @Mapping(target = "directorNombre", source = "director.nombre")
    @Mapping(target = "nombresGeneros", source = "peliculaGeneros", qualifiedByName = "nombresGeneros")
    PeliculaConGenerosResponseDTO toConGenerosResponse(Pelicula entity);

    @Named("nombresGeneros")
    default List<String> nombresGeneros(List<PeliculaGenero> peliculaGeneros) {
        if (peliculaGeneros == null || peliculaGeneros.isEmpty()) {
            return List.of();
        }
        return peliculaGeneros.stream().map(pg -> pg.getGenero().getNombre()).toList();
    }
}
