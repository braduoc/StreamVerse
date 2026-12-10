package cl.duoc.jv0101.streamverse.catalogo.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

/**
 * Entidad Resena. Lado "muchos" de la relacion N:1 con Contenido: cada
 * resena pertenece a exactamente un contenido.
 */
@Entity
@Table(name = "resenas")
public class Resena {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "El contenido asociado es obligatorio")
    @ManyToOne
    @JoinColumn(name = "contenido_id", nullable = false)
    @JsonIgnoreProperties("resenas")
    private Contenido contenido;

    @NotNull(message = "El id del usuario que comenta es obligatorio")
    @Column
    private Long usuarioId;

    @NotNull(message = "La calificacion es obligatoria")
    @Min(value = 1, message = "La calificacion minima es 1")
    @Max(value = 5, message = "La calificacion maxima es 5")
    @Column
    private Integer calificacion;

    @Column
    private String comentario;

    public Long getId() { return id; }

    public void setId(Long id) { this.id = id; }

    public Contenido getContenido() { return contenido; }

    public void setContenido(Contenido contenido) { this.contenido = contenido; }

    public Long getUsuarioId() { return usuarioId; }

    public void setUsuarioId(Long usuarioId) { this.usuarioId = usuarioId; }

    public Integer getCalificacion() { return calificacion; }

    public void setCalificacion(Integer calificacion) { this.calificacion = calificacion; }

    public String getComentario() { return comentario; }

    public void setComentario(String comentario) { this.comentario = comentario; }
}
