package cl.duoc.jv0101.streamverse.suscripciones.messaging;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.LinkedHashMap;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.sqs.SqsClient;
import software.amazon.awssdk.services.sqs.model.SendMessageRequest;
import software.amazon.awssdk.services.sqs.model.SendMessageResponse;
import cl.duoc.jv0101.streamverse.suscripciones.model.Suscripcion;

/**
 * ms-suscripciones es el PRODUCTOR de la cola Amazon SQS
 * "streamverse-suscripcion-activada" (ver infra/provision-cloud.sh, que la
 * crea junto a su DLQ con maxReceiveCount=3).
 *
 * El CONSUMIDOR es la funcion Lambda fn-notificaciones
 * (NotificacionSqsHandler), que no comparte código con este microservicio
 * (son despliegues independientes), asi que el "contrato" entre ambos es
 * el formato JSON del mensaje: debe calzar con el modelo
 * EventoNotificacion de notificaciones-svc (campos: tipo, usuarioId,
 * canal, asunto, mensaje).
 *
 * Si no hay cola configurada (perfil local, sin AWS) el publicador no
 * falla: simplemente deja constancia en el log y continua. Esto permite
 * seguir usando H2 + CRUD local sin credenciales de AWS, y activar el
 * envio real solo cuando SQS_QUEUE_URL esta presente (ambiente cloud).
 */
@Component
public class SqsEventoPublisher {

    private static final Logger log = LoggerFactory.getLogger(SqsEventoPublisher.class);

    private final ObjectMapper objectMapper = new ObjectMapper();
    private final SqsClient sqsClient;
    private final String queueUrl;

    public SqsEventoPublisher(
            @Value("${streamverse.sqs.queue-url:${SQS_QUEUE_URL:}}") String queueUrl,
            @Value("${streamverse.aws.region:${AWS_REGION:us-east-1}}") String region) {
        this.queueUrl = queueUrl;
        this.sqsClient = SqsClient.builder().region(Region.of(region)).build();
    }

    /**
     * Publica el evento SuscripcionActivada. Se invoca desde
     * SuscripcionService.create(), una vez que la suscripcion ya quedo
     * persistida en la base de datos relacional (persistencia primero,
     * notificacion despues: si falla el envio a la cola, el dato ya esta
     * a salvo y se puede reintentar la notificacion por separado).
     */
    public void publicarSuscripcionActivada(Suscripcion suscripcion) {
        Map<String, Object> evento = new LinkedHashMap<>();
        evento.put("tipo", "SUSCRIPCION_ACTIVADA");
        evento.put("usuarioId", suscripcion.getUsuarioId());
        evento.put("canal", "EMAIL");
        evento.put("asunto", "Tu suscripción StreamVerse está activa");
        evento.put("mensaje", "Tu plan " + suscripcion.getPlan()
                + " ya está activo (suscripción #" + suscripcion.getId() + ").");

        if (queueUrl == null || queueUrl.isBlank()) {
            log.info("[SQS no configurado] Se omite el envío real. Evento que se habría "
                    + "publicado en 'streamverse-suscripcion-activada': {}", evento);
            return;
        }

        try {
            String body = objectMapper.writeValueAsString(evento);
            SendMessageResponse respuesta = sqsClient.sendMessage(SendMessageRequest.builder()
                    .queueUrl(queueUrl)
                    .messageBody(body)
                    .build());
            log.info("Evento SuscripcionActivada publicado en SQS. messageId={}",
                    respuesta.messageId());
        } catch (Exception e) {
            // No se relanza la excepción: una falla al notificar NO debe
            // deshacer la suscripción ya guardada ni romper la respuesta
            // HTTP 201 al cliente. Queda registrada para seguimiento.
            log.error("No se pudo publicar el evento SuscripcionActivada en SQS", e);
        }
    }
}
