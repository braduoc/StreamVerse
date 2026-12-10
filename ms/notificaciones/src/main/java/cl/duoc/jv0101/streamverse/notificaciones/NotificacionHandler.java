package cl.duoc.jv0101.streamverse.notificaciones;

import com.amazonaws.services.lambda.runtime.Context;
import com.amazonaws.services.lambda.runtime.RequestHandler;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.Map;
import cl.duoc.jv0101.streamverse.notificaciones.gateway.LogNotificacionSender;
import cl.duoc.jv0101.streamverse.notificaciones.gateway.NotificacionSender;
import cl.duoc.jv0101.streamverse.notificaciones.model.EventoNotificacion;
import cl.duoc.jv0101.streamverse.notificaciones.service.NotificacionService;

/**
 * Punto de entrada Lambda de ms-notificaciones.
 *
 * Disparador: Amazon EventBridge, reglas "streamverse.suscripciones" y
 * "streamverse.catalogo" (fan-out: este servicio es uno de varios
 * consumidores del mismo bus de eventos).
 *
 * Sin base de datos propia (stateless) — ver docs/01_Arquitectura.md.
 */
public class NotificacionHandler implements RequestHandler<Map<String, Object>, Map<String, Object>> {

    private final ObjectMapper objectMapper = new ObjectMapper();
    private final NotificacionSender sender = new LogNotificacionSender();
    private final NotificacionService service = new NotificacionService(sender);

    @Override
    public Map<String, Object> handleRequest(Map<String, Object> input, Context context) {
        Object detailRaw = input.getOrDefault("detail", input);
        EventoNotificacion evento = objectMapper.convertValue(detailRaw, EventoNotificacion.class);

        if (context != null) {
            context.getLogger().log("Procesando notificación tipo " + evento.getTipo()
                    + " para usuario " + evento.getUsuarioId());
        }

        service.procesarEvento(evento);

        return Map.of(
                "status", "ok",
                "usuarioId", evento.getUsuarioId(),
                "tipo", evento.getTipo()
        );
    }
}
