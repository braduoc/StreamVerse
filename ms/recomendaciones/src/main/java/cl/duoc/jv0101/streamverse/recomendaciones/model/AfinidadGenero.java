package cl.duoc.jv0101.streamverse.recomendaciones.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "afinidades_genero")
public class AfinidadGenero {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long usuarioId;

    @Column(nullable = false)
    private String genero;

    @Column(nullable = false)
    private Integer frecuencia;

    protected AfinidadGenero() {
    }

    public AfinidadGenero(Long usuarioId, String genero, Integer frecuencia) {
        this.usuarioId = usuarioId;
        this.genero = genero;
        this.frecuencia = frecuencia;
    }

    public Long getId() { return id; }
    public Long getUsuarioId() { return usuarioId; }
    public String getGenero() { return genero; }
    public Integer getFrecuencia() { return frecuencia; }
    public void setFrecuencia(Integer frecuencia) { this.frecuencia = frecuencia; }
}
