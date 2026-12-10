package cl.duoc.jv0101.streamverse.analitica.model;

import java.time.Instant;

/**
 * Evento de audiencia a registrar en el data lake (RF-08). Se origina en
 * ms-reproduccion (progreso/finalización de reproducción) y llega aquí de
 * forma asíncrana vía EventBridge, sin bloquear la operación de venta ni
 * de reproducción.
 */
public class EventoAudiencia {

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
