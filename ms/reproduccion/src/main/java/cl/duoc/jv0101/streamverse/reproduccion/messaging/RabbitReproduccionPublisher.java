package cl.duoc.jv0101.streamverse.reproduccion.messaging;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.LinkedHashMap;
import java.util.Map;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;
import cl.duoc.jv0101.streamverse.reproduccion.model.Reproduccion;

@Component
public class RabbitReproduccionPublisher {

    private static final String EXCHANGE = "streamverse.events";
    private static final String ROUTING_KEY = "reproduccion.progreso";

    private final ObjectMapper objectMapper;
    private final RabbitTemplate rabbitTemplate;

    public RabbitReproduccionPublisher(ObjectMapper objectMapper, RabbitTemplate rabbitTemplate) {
        this.objectMapper = objectMapper;
        this.rabbitTemplate = rabbitTemplate;
    }

    public void publicarProgreso(Reproduccion reproduccion) {
        Map<String, Object> evento = new LinkedHashMap<>();
        evento.put("usuarioId", reproduccion.getUsuarioId());
        evento.put("contenidoId", reproduccion.getContenidoId());
        evento.put("genero", reproduccion.getGenero());
        evento.put("progresoSegundos", reproduccion.getProgresoSegundos());
        evento.put("estado", reproduccion.getEstado());

        try {
            rabbitTemplate.convertAndSend(EXCHANGE, ROUTING_KEY, objectMapper.writeValueAsString(evento));
        } catch (JsonProcessingException e) {
            throw new IllegalStateException("No se pudo serializar el evento de reproducción", e);
        }
    }
}
