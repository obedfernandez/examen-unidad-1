package pe.edu.upeu.examenunidad1.dto.genero;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class GeneroRequestDTO {

    @NotBlank
    @Size(max = 50)
    private String nombre;

    @Size(max = 300)
    private String descripcion;
}
