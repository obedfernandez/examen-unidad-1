package pe.edu.upeu.examenunidad1.service;

import java.util.List;
import java.util.UUID;
import pe.edu.upeu.examenunidad1.dto.genero.GeneroRequestDTO;
import pe.edu.upeu.examenunidad1.dto.genero.GeneroResponseDTO;

public interface GeneroService {

    List<GeneroResponseDTO> listar();

    GeneroResponseDTO obtener(UUID id);

    GeneroResponseDTO crear(GeneroRequestDTO dto);

    GeneroResponseDTO actualizar(UUID id, GeneroRequestDTO dto);

    void eliminar(UUID id);
}
