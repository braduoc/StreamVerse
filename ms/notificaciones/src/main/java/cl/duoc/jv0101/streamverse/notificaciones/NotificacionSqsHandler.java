package cl.duoc.jv0101.streamverse.notificaciones;

import com.amazonaws.services.lambda.runtime.Context;
import com.amazonaws.services.lambda.runtime.RequestHandler;
import com.amazonaws.services.lambda.runtime.events.SQSEvent;
import com.amazonaws.services.lambda.runtime.events.SQSEvent.SQSMessage;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import cl.duoc.jv0101.streamverse.notificaciones.gateway.LogNotificacionSender;
import cl.duoc.jv0101.streamverse.notificaciones.gateway.NotificacionSender;
import cl.duoc.jv0101.streamverse.notificaciones.model.EventoNotificacion;
import cl.duoc.jv0101.streamverse.notificaciones.service.NotificacionService;

/**
 * Punto de entrada Lambda de ms-notificaciones como CONSUMIDOR de la cola
 * Amazon SQS "streamverse-suscripcion-activada".
 *
 * El PRODUCTOR es ms-suscripciones (ver SqsEventoPublisher en
 * suscripciones-svc), que publica un mensaje cada vez que se crea una
 * suscripcion. Esta funcion queda suscrita a esa cola mediante un Event
 * Source Mapping (ver infra/provision-cloud.sh y
 * infra/attach-sqs-trigger.sh), distinto del disparador por EventBridge
 * que ya usa NotificacionHandler para los eventos de catalogo/estrenos:
 * una misma funcion de notificaciones puede recibir trabajo desde dos
 * fuentes distintas (bus de eventos y cola), cada una con su propio
 * handler porque el "shape" del payload de entrada es distinto.
 *
 * Reporta fallos parciales (ReportBatchItemFailures): si un mensaje del
 * lote falla, solo ESE mensaje vuelve a la cola para reintento (hasta
 * agotar maxReceiveCount=3 y caer a la DLQ); los demas mensajes del lote
 * que sí se procesaron bien no se reintentan.
 */
public class NotificacionSqsHandler implements RequestHandler<SQSEvent, Map<String, Object>> {

    private final ObjectMapper objectMapper = new ObjectMapper();
    private final NotificacionSender sender = new LogNotificacionSender();
    private final NotificacionService service = new NotificacionService(sender);

    @Override
    public Map<String, Object> handleRequest(SQSEvent event, Context context) {
        List<Map<String, String>> fallidos = new ArrayList<>();

        for (SQSMessage mensaje : event.getRecords()) {
            try {
                EventoNotificacion evento = objectMapper.readValue(mensaje.getBody(), EventoNotificacion.class);

                if (context != null) {
                    context.getLogger().log("SQS -> procesando mensaje " + mensaje.getMessageId()
                            + " tipo=" + evento.getTipo() + " usuarioId=" + evento.getUsuarioId());
                }

                service.procesarEvento(evento);

            } catch (Exception e) {
                if (context != null) {
                    context.getLogger().log("Error procesando mensaje " + mensaje.getMessageId()
                            + ": " + e.getMessage());
                }
                fallidos.add(Map.of("itemIdentifier", mensaje.getMessageId()));
            }
        }

        return Map.of("batchItemFailures", fallidos);
    }
}
