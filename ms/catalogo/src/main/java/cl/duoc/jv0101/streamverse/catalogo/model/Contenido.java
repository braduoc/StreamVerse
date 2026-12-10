package cl.duoc.jv0101.streamverse.catalogo.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import java.util.ArrayList;
import java.util.List;

/**
 * Entidad Contenido. Lado "uno" de la relacion 1:N con Resena: un
 * contenido (pelicula/serie) puede tener muchas resenas de usuarios.
 * Ver {@link Resena} para el lado @ManyToOne.
 */
@Entity
@Table(name = "contenidos")
public class Contenido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Título del contenido es obligatorio")
    @Column
    private String titulo;

    @Column
    private String genero;

    @Column
    private String tipo;

    @Column
    private Integer anio;

    @OneToMany(mappedBy = "contenido", cascade = CascadeType.ALL,
            orphanRemoval = true, fetch = FetchType.LAZY)
    @JsonIgnoreProperties("contenido")
    private List<Resena> resenas = new ArrayList<>();

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitulo() { return titulo; }

    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getGenero() { return genero; }

    public void setGenero(String genero) { this.genero = genero; }

    public String getTipo() { return tipo; }

    public void setTipo(String tipo) { this.tipo = tipo; }

    public Integer getAnio() { return anio; }

    public void setAnio(Integer anio) { this.anio = anio; }

    public List<Resena> getResenas() { return resenas; }

    public void setResenas(List<Resena> resenas) { this.resenas = resenas; }

    public void addResena(Resena resena) {
        resenas.add(resena);
        resena.setContenido(this);
    }

}