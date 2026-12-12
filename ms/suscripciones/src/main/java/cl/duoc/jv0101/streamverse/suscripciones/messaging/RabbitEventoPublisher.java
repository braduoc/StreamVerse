package cl.duoc.jv0101.streamverse.suscripciones.messaging;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.LinkedHashMap;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.AmqpException;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;
import cl.duoc.jv0101.streamverse.suscripciones.model.Suscripcion;

@Component
public class RabbitEventoPublisher {

    private static final Logger log = LoggerFactory.getLogger(RabbitEventoPublisher.class);
    private static final String EXCHANGE = "streamverse.events";
    private static final String ROUTING_KEY = "suscripciones.activada";

    private final ObjectMapper objectMapper;
    private final RabbitTemplate rabbitTemplate;

    public RabbitEventoPublisher(ObjectMapper objectMapper, RabbitTemplate rabbitTemplate) {
        this.objectMapper = objectMapper;
        this.rabbitTemplate = rabbitTemplate;
    }

    public void publicarSuscripcionActivada(Suscripcion suscripcion) {
        Map<String, Object> evento = new LinkedHashMap<>();
        evento.put("tipo", "SUSCRIPCION_ACTIVADA");
        evento.put("usuarioId", suscripcion.getUsuarioId());
        evento.put("canal", "EMAIL");
        evento.put("asunto", "Tu suscripción StreamVerse está activa");
        evento.put("mensaje", "Tu plan " + suscripcion.getPlan()
                + " ya está activo (suscripción #" + suscripcion.getId() + ").");

        try {
            rabbitTemplate.convertAndSend(EXCHANGE, ROUTING_KEY, objectMapper.writeValueAsString(evento));
            log.info("Evento SuscripcionActivada publicado en RabbitMQ");
        } catch (JsonProcessingException | AmqpException e) {
            log.error("No se pudo publicar el evento SuscripcionActivada en RabbitMQ", e);
        }
    }
}
