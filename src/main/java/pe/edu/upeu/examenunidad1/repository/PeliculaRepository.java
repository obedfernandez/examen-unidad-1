package pe.edu.upeu.examenunidad1.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import pe.edu.upeu.examenunidad1.domain.Pelicula;

public interface PeliculaRepository extends JpaRepository<Pelicula, UUID> {

    @Query(
            "SELECT DISTINCT p FROM Pelicula p JOIN FETCH p.director d LEFT JOIN FETCH p.peliculaGeneros pg LEFT JOIN FETCH pg.genero")
    List<Pelicula> findAllWithDirectorAndGeneros();

    @Query(
            "SELECT DISTINCT p FROM Pelicula p JOIN FETCH p.director d LEFT JOIN FETCH p.peliculaGeneros pg LEFT JOIN FETCH pg.genero WHERE p.id = :id")
    Optional<Pelicula> findWithDirectorAndGenerosById(@Param("id") UUID id);
}
