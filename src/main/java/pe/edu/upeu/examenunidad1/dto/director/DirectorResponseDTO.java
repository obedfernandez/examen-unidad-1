package pe.edu.upeu.examenunidad1.dto.director;

import java.util.UUID;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DirectorResponseDTO {

    private UUID id;
    private String nombre;
    private String nacionalidad;
    private Integer anyoNacimiento;
}
