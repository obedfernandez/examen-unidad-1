package pe.edu.upeu.examenunidad1.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import java.util.UUID;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(
        name = "peliculas_generos",
        uniqueConstraints =
                @UniqueConstraint(name = "uk_pelicula_genero", columnNames = {"pelicula_id", "genero_id"}))
@Getter
@Setter
@NoArgsConstructor
public class PeliculaGenero {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "pelicula_id",
            nullable = false,
            foreignKey = @ForeignKey(name = "fk_pelicula_genero_pelicula"))
    private Pelicula pelicula;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "genero_id",
            nullable = false,
            foreignKey = @ForeignKey(name = "fk_pelicula_genero_genero"))
    private Genero genero;
}
