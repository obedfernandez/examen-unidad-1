package pe.edu.upeu.examenunidad1.service.impl;

import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import pe.edu.upeu.examenunidad1.domain.Genero;
import pe.edu.upeu.examenunidad1.dto.genero.GeneroRequestDTO;
import pe.edu.upeu.examenunidad1.dto.genero.GeneroResponseDTO;
import pe.edu.upeu.examenunidad1.mapper.GeneroMapper;
import pe.edu.upeu.examenunidad1.repository.GeneroRepository;
import pe.edu.upeu.examenunidad1.service.GeneroService;

@Service
@RequiredArgsConstructor
@Transactional
public class GeneroServiceImpl implements GeneroService {

    private final GeneroRepository generoRepository;
    private final GeneroMapper generoMapper;

    @Override
    @Transactional(readOnly = true)
    public List<GeneroResponseDTO> listar() {
        return generoRepository.findAll().stream().map(generoMapper::toResponse).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public GeneroResponseDTO obtener(UUID id) {
        Genero genero =
                generoRepository
                        .findById(id)
                        .orElseThrow(
                                () ->
                                        new ResponseStatusException(
                                                HttpStatus.NOT_FOUND, "Género no encontrado"));
        return generoMapper.toResponse(genero);
    }

    @Override
    public GeneroResponseDTO crear(GeneroRequestDTO dto) {
        Genero genero = generoMapper.toEntity(dto);
        Genero guardado = generoRepository.save(genero);
        return generoMapper.toResponse(guardado);
    }

    @Override
    public GeneroResponseDTO actualizar(UUID id, GeneroRequestDTO dto) {
        Genero genero =
                generoRepository
                        .findById(id)
                        .orElseThrow(
                                () ->
                                        new ResponseStatusException(
                                                HttpStatus.NOT_FOUND, "Género no encontrado"));
        generoMapper.updateEntity(dto, genero);
        return generoMapper.toResponse(genero);
    }

    @Override
    public void eliminar(UUID id) {
        Genero genero =
                generoRepository
                        .findById(id)
                        .orElseThrow(
                                () ->
                                        new ResponseStatusException(
                                                HttpStatus.NOT_FOUND, "Género no encontrado"));
        generoRepository.delete(genero);
    }
}
