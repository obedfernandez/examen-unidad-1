package pe.edu.upeu.examenunidad1.service.impl;

import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import pe.edu.upeu.examenunidad1.domain.Director;
import pe.edu.upeu.examenunidad1.dto.director.DirectorRequestDTO;
import pe.edu.upeu.examenunidad1.dto.director.DirectorResponseDTO;
import pe.edu.upeu.examenunidad1.mapper.DirectorMapper;
import pe.edu.upeu.examenunidad1.repository.DirectorRepository;
import pe.edu.upeu.examenunidad1.service.DirectorService;

@Service
@RequiredArgsConstructor
@Transactional
public class DirectorServiceImpl implements DirectorService {

    private final DirectorRepository directorRepository;
    private final DirectorMapper directorMapper;

    @Override
    @Transactional(readOnly = true)
    public List<DirectorResponseDTO> listar() {
        return directorRepository.findAll().stream().map(directorMapper::toResponse).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public DirectorResponseDTO obtener(UUID id) {
        Director director =
                directorRepository
                        .findById(id)
                        .orElseThrow(
                                () ->
                                        new ResponseStatusException(
                                                HttpStatus.NOT_FOUND, "Director no encontrado"));
        return directorMapper.toResponse(director);
    }

    @Override
    public DirectorResponseDTO crear(DirectorRequestDTO dto) {
        Director director = directorMapper.toEntity(dto);
        Director guardado = directorRepository.save(director);
        return directorMapper.toResponse(guardado);
    }

    @Override
    public DirectorResponseDTO actualizar(UUID id, DirectorRequestDTO dto) {
        Director director =
                directorRepository
                        .findById(id)
                        .orElseThrow(
                                () ->
                                        new ResponseStatusException(
                                                HttpStatus.NOT_FOUND, "Director no encontrado"));
        directorMapper.updateEntity(dto, director);
        return directorMapper.toResponse(director);
    }

    @Override
    public void eliminar(UUID id) {
        Director director =
                directorRepository
                        .findById(id)
                        .orElseThrow(
                                () ->
                                        new ResponseStatusException(
                                                HttpStatus.NOT_FOUND, "Director no encontrado"));
        directorRepository.delete(director);
    }
}
