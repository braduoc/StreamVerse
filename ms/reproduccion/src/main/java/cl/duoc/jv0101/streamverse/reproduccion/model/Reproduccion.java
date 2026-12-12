package cl.duoc.jv0101.streamverse.reproduccion.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "reproducciones")
public class Reproduccion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "Id del suscriptor que reproduce es obligatorio")
    @Column
    private Long usuarioId;

    @NotNull(message = "Id del contenido reproducido es obligatorio")
    @Column
    private Long contenidoId;

    @Column
    private Integer progresoSegundos;

    @Column
    private String genero;

    @Column
    private String estado;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getUsuarioId() { return usuarioId; }

    public void setUsuarioId(Long usuarioId) { this.usuarioId = usuarioId; }

    public Long getContenidoId() { return contenidoId; }

    public void setContenidoId(Long contenidoId) { this.contenidoId = contenidoId; }

    public Integer getProgresoSegundos() { return progresoSegundos; }

    public void setProgresoSegundos(Integer progresoSegundos) { this.progresoSegundos = progresoSegundos; }

    public String getGenero() { return genero; }

    public void setGenero(String genero) { this.genero = genero; }

    public String getEstado() { return estado; }

    public void setEstado(String estado) { this.estado = estado; }

}