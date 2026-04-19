package pe.edu.upeu.examenunidad1.service;

import java.util.List;
import java.util.UUID;
import pe.edu.upeu.examenunidad1.dto.director.DirectorRequestDTO;
import pe.edu.upeu.examenunidad1.dto.director.DirectorResponseDTO;

public interface DirectorService {

    List<DirectorResponseDTO> listar();

    DirectorResponseDTO obtener(UUID id);

    DirectorResponseDTO crear(DirectorRequestDTO dto);

    DirectorResponseDTO actualizar(UUID id, DirectorRequestDTO dto);

    void eliminar(UUID id);
}
