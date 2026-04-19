package pe.edu.upeu.examenunidad1.controller;

import jakarta.validation.Valid;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pe.edu.upeu.examenunidad1.dto.pelicula.PeliculaConGenerosRequestDTO;
import pe.edu.upeu.examenunidad1.dto.pelicula.PeliculaConGenerosResponseDTO;
import pe.edu.upeu.examenunidad1.dto.pelicula.PeliculaRequestDTO;
import pe.edu.upeu.examenunidad1.dto.pelicula.PeliculaResponseDTO;
import pe.edu.upeu.examenunidad1.service.PeliculaService;

@RestController
@RequestMapping("/peliculas")
@RequiredArgsConstructor
public class PeliculaController {

    private final PeliculaService peliculaService;

    @GetMapping
    public ResponseEntity<List<PeliculaResponseDTO>> listar() {
        return ResponseEntity.ok(peliculaService.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PeliculaResponseDTO> obtener(@PathVariable UUID id) {
        return ResponseEntity.ok(peliculaService.obtener(id));
    }

    @PostMapping
    public ResponseEntity<PeliculaResponseDTO> crear(@Valid @RequestBody PeliculaRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(peliculaService.crear(dto));
    }

    @PostMapping("/con-generos")
    public ResponseEntity<PeliculaConGenerosResponseDTO> crearConGeneros(
            @Valid @RequestBody PeliculaConGenerosRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(peliculaService.crearConGeneros(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PeliculaResponseDTO> actualizar(
            @PathVariable UUID id, @Valid @RequestBody PeliculaRequestDTO dto) {
        return ResponseEntity.ok(peliculaService.actualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable UUID id) {
        peliculaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
