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
import pe.edu.upeu.examenunidad1.dto.director.DirectorRequestDTO;
import pe.edu.upeu.examenunidad1.dto.director.DirectorResponseDTO;
import pe.edu.upeu.examenunidad1.service.DirectorService;

@RestController
@RequestMapping("/directores")
@RequiredArgsConstructor
public class DirectorController {

    private final DirectorService directorService;

    @GetMapping
    public ResponseEntity<List<DirectorResponseDTO>> listar() {
        return ResponseEntity.ok(directorService.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<DirectorResponseDTO> obtener(@PathVariable UUID id) {
        return ResponseEntity.ok(directorService.obtener(id));
    }

    @PostMapping
    public ResponseEntity<DirectorResponseDTO> crear(@Valid @RequestBody DirectorRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(directorService.crear(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<DirectorResponseDTO> actualizar(
            @PathVariable UUID id, @Valid @RequestBody DirectorRequestDTO dto) {
        return ResponseEntity.ok(directorService.actualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable UUID id) {
        directorService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
