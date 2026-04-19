package pe.edu.upeu.examenunidad1.domain;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "peliculas")
@Getter
@Setter
@NoArgsConstructor
public class Pelicula {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false, unique = true, length = 200)
    private String titulo;

    @Column(length = 1000)
    private String sinopsis;

    @Column(nullable = false)
    private Integer anyoEstreno;

    @Column(nullable = false)
    private Integer duracionMinutos;

    @Column(length = 10)
    private String clasificacion;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "director_id",
            nullable = false,
            foreignKey = @ForeignKey(name = "fk_pelicula_director"))
    private Director director;

    @OneToMany(
            mappedBy = "pelicula",
            cascade = CascadeType.ALL,
            orphanRemoval = true,
            fetch = FetchType.LAZY)
    private List<PeliculaGenero> peliculaGeneros = new ArrayList<>();
}
