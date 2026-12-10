package cl.duoc.jv0101.streamverse.notificaciones.model;

/**
 * Representa un evento de dominio que debe traducirse en una notificación
 * (correo o push) hacia un usuario. Publicado por ms-suscripciones
 * (activación/cancelación) o ms-catalogo (nuevo estreno) vía EventBridge.
 */
public class EventoNotificacion {

    private String tipo;        // ESTRENO | SUSCRIPCION_ACTIVADA | SUSCRIPCION_CANCELADA
    private Long usuarioId;
    private String canal;       // EMAIL | PUSH
    private String asunto;
    private String mensaje;

    public EventoNotificacion() {
    }

    public EventoNotificacion(String tipo, Long usuarioId, String canal, String asunto, String mensaje) {
        this.tipo = tipo;
        this.usuarioId = usuarioId;
        this.canal = canal;
        this.asunto = asunto;
        this.mensaje = mensaje;
    }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public Long getUsuarioId() { return usuarioId; }
    public void setUsuarioId(Long usuarioId) { this.usuarioId = usuarioId; }

    public String getCanal() { return canal; }
    public void setCanal(String canal) { this.canal = canal; }

    public String getAsunto() { return asunto; }
    public void setAsunto(String asunto) { this.asunto = asunto; }

    public String getMensaje() { return mensaje; }
    public void setMensaje(String mensaje) { this.mensaje = mensaje; }
}
