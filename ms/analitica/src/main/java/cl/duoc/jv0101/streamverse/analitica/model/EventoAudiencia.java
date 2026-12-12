package cl.duoc.jv0101.streamverse.analitica.model;

import java.time.Instant;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * Evento de audiencia a registrar en el data lake (RF-08). Se origina en
 * ms-reproduccion (progreso/finalización de reproducción) y llega aquí de
 * forma asíncrona vía RabbitMQ, sin bloquear la operación de venta ni
 * de reproducción.
 */
@Entity
@Table(name = "eventos_audiencia")
public class EventoAudiencia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long usuarioId;
    private Long contenidoId;
    private String genero;
    private String estado;         // en_progreso | completado
    private Integer progresoSegundos;
    private String timestamp;      // ISO-8601; se autocompleta si no viene informado

    public EventoAudiencia() {
    }

    public EventoAudiencia(Long usuarioId, Long contenidoId, String genero, String estado,
            Integer progresoSegundos, String timestamp) {
        this.usuarioId = usuarioId;
        this.contenidoId = contenidoId;
        this.genero = genero;
        this.estado = estado;
        this.progresoSegundos = progresoSegundos;
        this.timestamp = timestamp;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getUsuarioId() { return usuarioId; }
    public void setUsuarioId(Long usuarioId) { this.usuarioId = usuarioId; }

    public Long getContenidoId() { return contenidoId; }
    public void setContenidoId(Long contenidoId) { this.contenidoId = contenidoId; }

    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public Integer getProgresoSegundos() { return progresoSegundos; }
    public void setProgresoSegundos(Integer progresoSegundos) { this.progresoSegundos = progresoSegundos; }

    public String getTimestamp() { return timestamp; }
    public void setTimestamp(String timestamp) { this.timestamp = timestamp; }

    public void completarTimestampSiFalta() {
        if (this.timestamp == null || this.timestamp.isBlank()) {
            this.timestamp = Instant.now().toString();
        }
    }
}
