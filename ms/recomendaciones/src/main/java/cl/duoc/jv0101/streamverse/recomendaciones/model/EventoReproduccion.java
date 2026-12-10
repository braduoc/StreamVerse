package cl.duoc.jv0101.streamverse.recomendaciones.model;

/**
 * Representa el evento de dominio "progreso de reproducción" publicado por
 * ms-reproduccion en EventBridge y consumido aquí para generar recomendaciones.
 */
public class EventoReproduccion {

    private Long usuarioId;
    private Long contenidoId;
    private String genero;
    private Integer progresoSegundos;
    private String estado; // en_progreso | completado

    public EventoReproduccion() {
    }

    public EventoReproduccion(Long usuarioId, Long contenidoId, String genero,
            Integer progresoSegundos, String estado) {
        this.usuarioId = usuarioId;
        this.contenidoId = contenidoId;
        this.genero = genero;
        this.progresoSegundos = progresoSegundos;
        this.estado = estado;
    }

    public Long getUsuarioId() { return usuarioId; }
    public void setUsuarioId(Long usuarioId) { this.usuarioId = usuarioId; }

    public Long getContenidoId() { return contenidoId; }
    public void setContenidoId(Long contenidoId) { this.contenidoId = contenidoId; }

    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }

    public Integer getProgresoSegundos() { return progresoSegundos; }
    public void setProgresoSegundos(Integer progresoSegundos) { this.progresoSegundos = progresoSegundos; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}
