package pe.edu.upeu.examenunidad1.repository;

import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.upeu.examenunidad1.domain.Genero;

public interface GeneroRepository extends JpaRepository<Genero, UUID> {}
