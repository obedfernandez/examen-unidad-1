package pe.edu.upeu.examenunidad1.dto.genero;

import java.util.UUID;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class GeneroResponseDTO {

    private UUID id;
    private String nombre;
    private String descripcion;
}
