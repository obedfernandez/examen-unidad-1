package pe.edu.upeu.examenunidad1.dto.pelicula;

import java.util.List;
import java.util.UUID;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PeliculaConGenerosResponseDTO {

    private UUID id;
    private String titulo;
    private String sinopsis;
    private Integer anyoEstreno;
    private Integer duracionMinutos;
    private String clasificacion;
    private String directorNombre;
    private List<String> nombresGeneros;
}
