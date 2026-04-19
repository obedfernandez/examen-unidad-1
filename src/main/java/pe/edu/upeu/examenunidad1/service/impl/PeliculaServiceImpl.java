package pe.edu.upeu.examenunidad1.service.impl;

import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import pe.edu.upeu.examenunidad1.domain.Director;
import pe.edu.upeu.examenunidad1.domain.Genero;
import pe.edu.upeu.examenunidad1.domain.Pelicula;
import pe.edu.upeu.examenunidad1.domain.PeliculaGenero;
import pe.edu.upeu.examenunidad1.dto.pelicula.PeliculaConGenerosRequestDTO;
import pe.edu.upeu.examenunidad1.dto.pelicula.PeliculaConGenerosResponseDTO;
import pe.edu.upeu.examenunidad1.dto.pelicula.PeliculaRequestDTO;
import pe.edu.upeu.examenunidad1.dto.pelicula.PeliculaResponseDTO;
import pe.edu.upeu.examenunidad1.mapper.PeliculaMapper;
import pe.edu.upeu.examenunidad1.repository.DirectorRepository;
import pe.edu.upeu.examenunidad1.repository.GeneroRepository;
import pe.edu.upeu.examenunidad1.repository.PeliculaRepository;
import pe.edu.upeu.examenunidad1.service.PeliculaService;

@Service
@RequiredArgsConstructor
@Transactional
public class PeliculaServiceImpl implements PeliculaService {

    private final PeliculaRepository peliculaRepository;
    private final DirectorRepository directorRepository;
    private final GeneroRepository generoRepository;
    private final PeliculaMapper peliculaMapper;

    @Override
    @Transactional(readOnly = true)
    public List<PeliculaResponseDTO> listar() {
        return peliculaRepository.findAllWithDirectorAndGeneros().stream()
                .map(peliculaMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public PeliculaResponseDTO obtener(UUID id) {
        Pelicula pelicula = cargarConRelaciones(id);
        return peliculaMapper.toResponse(pelicula);
    }

    @Override
    public PeliculaResponseDTO crear(PeliculaRequestDTO dto) {
        Director director = buscarDirector(dto.getDirectorId());
        Pelicula pelicula = peliculaMapper.toEntity(dto);
        pelicula.setDirector(director);
        Pelicula guardada = peliculaRepository.save(pelicula);
        return peliculaMapper.toResponse(cargarConRelaciones(guardada.getId()));
    }

    @Override
    public PeliculaResponseDTO actualizar(UUID id, PeliculaRequestDTO dto) {
        Pelicula pelicula =
                peliculaRepository
                        .findById(id)
                        .orElseThrow(
                                () ->
                                        new ResponseStatusException(
                                                HttpStatus.NOT_FOUND, "Película no encontrada"));
        peliculaMapper.updateEntity(dto, pelicula);
        pelicula.setDirector(buscarDirector(dto.getDirectorId()));
        return peliculaMapper.toResponse(cargarConRelaciones(pelicula.getId()));
    }

    @Override
    public void eliminar(UUID id) {
        Pelicula pelicula =
                peliculaRepository
                        .findById(id)
                        .orElseThrow(
                                () ->
                                        new ResponseStatusException(
                                                HttpStatus.NOT_FOUND, "Película no encontrada"));
        peliculaRepository.delete(pelicula);
    }

    @Override
    public PeliculaConGenerosResponseDTO crearConGeneros(PeliculaConGenerosRequestDTO dto) {
        Director director = buscarDirector(dto.getDirectorId());
        Pelicula pelicula = peliculaMapper.toEntity(dto);
        pelicula.setDirector(director);

        for (UUID generoId : dto.getGeneroIds()) {
            Genero genero =
                    generoRepository
                            .findById(generoId)
                            .orElseThrow(
                                    () ->
                                            new ResponseStatusException(
                                                    HttpStatus.NOT_FOUND, "Género no encontrado"));
            PeliculaGenero enlace = new PeliculaGenero();
            enlace.setPelicula(pelicula);
            enlace.setGenero(genero);
            pelicula.getPeliculaGeneros().add(enlace);
        }

        Pelicula guardada = peliculaRepository.save(pelicula);
        return peliculaMapper.toConGenerosResponse(cargarConRelaciones(guardada.getId()));
    }

    private Pelicula cargarConRelaciones(UUID id) {
        return peliculaRepository
                .findWithDirectorAndGenerosById(id)
                .orElseThrow(
                        () ->
                                new ResponseStatusException(
                                        HttpStatus.NOT_FOUND, "Película no encontrada"));
    }

    private Director buscarDirector(UUID id) {
        return directorRepository
                .findById(id)
                .orElseThrow(
                        () ->
                                new ResponseStatusException(
                                        HttpStatus.NOT_FOUND, "Director no encontrado"));
    }
}
