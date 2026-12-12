package cl.duoc.jv0101.streamverse.notificaciones.service;

import java.util.Set;
import org.springframework.stereotype.Service;
import cl.duoc.jv0101.streamverse.notificaciones.gateway.NotificacionSender;
import cl.duoc.jv0101.streamverse.notificaciones.model.EventoNotificacion;

/**
 * Lógica de negocio de notificaciones: valida el evento, decide el canal
 * por defecto si no viene informado, y delega el envío físico al
 * NotificacionSender. Sin estado propio (stateless).
 */
@Service
public class NotificacionService {

    private static final Set<String> TIPOS_VALIDOS = Set.of(
            "ESTRENO", "SUSCRIPCION_ACTIVADA", "SUSCRIPCION_CANCELADA");

    private final NotificacionSender sender;

    public NotificacionService(NotificacionSender sender) {
        this.sender = sender;
    }

    public void procesarEvento(EventoNotificacion evento) {
        if (evento == null || evento.getUsuarioId() == null) {
            throw new IllegalArgumentException("El evento debe incluir usuarioId");
        }
        if (evento.getTipo() == null || !TIPOS_VALIDOS.contains(evento.getTipo())) {
            throw new IllegalArgumentException("Tipo de evento no soportado: " + evento.getTipo());
        }

        String canal = evento.getCanal() != null ? evento.getCanal() : "EMAIL";
        String asunto = evento.getAsunto() != null ? evento.getAsunto() : asuntoPorDefecto(evento.getTipo());
        String mensaje = evento.getMensaje() != null ? evento.getMensaje() : mensajePorDefecto(evento.getTipo());

        sender.enviar(canal, evento.getUsuarioId(), asunto, mensaje);
    }

    private String asuntoPorDefecto(String tipo) {
        return switch (tipo) {
            case "ESTRENO" -> "Nuevo estreno en StreamVerse";
            case "SUSCRIPCION_ACTIVADA" -> "Tu suscripción está activa";
            case "SUSCRIPCION_CANCELADA" -> "Tu suscripción fue cancelada";
            default -> "Notificación de StreamVerse";
        };
    }

    private String mensajePorDefecto(String tipo) {
        return switch (tipo) {
            case "ESTRENO" -> "Hay contenido nuevo esperándote.";
            case "SUSCRIPCION_ACTIVADA" -> "Ya puedes disfrutar todo el catálogo.";
            case "SUSCRIPCION_CANCELADA" -> "Lamentamos verte partir.";
            default -> "";
        };
    }
}
