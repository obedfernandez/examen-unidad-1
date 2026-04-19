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
import pe.edu.upeu.examenunidad1.dto.genero.GeneroRequestDTO;
import pe.edu.upeu.examenunidad1.dto.genero.GeneroResponseDTO;
import pe.edu.upeu.examenunidad1.service.GeneroService;

@RestController
@RequestMapping("/generos")
@RequiredArgsConstructor
public class GeneroController {

    private final GeneroService generoService;

    @GetMapping
    public ResponseEntity<List<GeneroResponseDTO>> listar() {
        return ResponseEntity.ok(generoService.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<GeneroResponseDTO> obtener(@PathVariable UUID id) {
        return ResponseEntity.ok(generoService.obtener(id));
    }

    @PostMapping
    public ResponseEntity<GeneroResponseDTO> crear(@Valid @RequestBody GeneroRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(generoService.crear(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<GeneroResponseDTO> actualizar(
            @PathVariable UUID id, @Valid @RequestBody GeneroRequestDTO dto) {
        return ResponseEntity.ok(generoService.actualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable UUID id) {
        generoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
