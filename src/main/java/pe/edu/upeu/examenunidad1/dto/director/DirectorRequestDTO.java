package pe.edu.upeu.examenunidad1.dto.director;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DirectorRequestDTO {

    @NotBlank
    @Size(max = 100)
    private String nombre;

    @Size(max = 100)
    private String nacionalidad;

    private Integer anyoNacimiento;
}
