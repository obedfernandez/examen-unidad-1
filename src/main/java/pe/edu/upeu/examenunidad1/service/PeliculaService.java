package pe.edu.upeu.examenunidad1.service;

import java.util.List;
import java.util.UUID;
import pe.edu.upeu.examenunidad1.dto.pelicula.PeliculaConGenerosRequestDTO;
import pe.edu.upeu.examenunidad1.dto.pelicula.PeliculaConGenerosResponseDTO;
import pe.edu.upeu.examenunidad1.dto.pelicula.PeliculaRequestDTO;
import pe.edu.upeu.examenunidad1.dto.pelicula.PeliculaResponseDTO;

public interface PeliculaService {

    List<PeliculaResponseDTO> listar();

    PeliculaResponseDTO obtener(UUID id);

    PeliculaResponseDTO crear(PeliculaRequestDTO dto);

    PeliculaResponseDTO actualizar(UUID id, PeliculaRequestDTO dto);

    void eliminar(UUID id);

    PeliculaConGenerosResponseDTO crearConGeneros(PeliculaConGenerosRequestDTO dto);
}
