package pe.edu.upeu.examenunidad1.dto.pelicula;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import java.util.List;
import java.util.UUID;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PeliculaConGenerosRequestDTO {

    @NotBlank
    @Size(max = 200)
    private String titulo;

    @Size(max = 1000)
    private String sinopsis;

    @NotNull
    private Integer anyoEstreno;

    @NotNull
    @Positive
    private Integer duracionMinutos;

    @Size(max = 10)
    private String clasificacion;

    @NotNull
    private UUID directorId;

    @NotEmpty
    private List<UUID> generoIds;
}
