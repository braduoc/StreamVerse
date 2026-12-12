package cl.duoc.jv0101.streamverse.recomendaciones;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;
import cl.duoc.jv0101.streamverse.recomendaciones.model.EventoReproduccion;
import cl.duoc.jv0101.streamverse.recomendaciones.service.RecomendacionService;

@Component
public class RecomendacionEventListener {

    private final ObjectMapper objectMapper;
    private final RecomendacionService service;

    public RecomendacionEventListener(ObjectMapper objectMapper, RecomendacionService service) {
        this.objectMapper = objectMapper;
        this.service = service;
    }

    @RabbitListener(queues = "streamverse.recomendaciones.reproduccion")
    public void recibir(String payload) throws Exception {
        EventoReproduccion evento = objectMapper.readValue(payload, EventoReproduccion.class);
        service.procesarEvento(evento);
    }
}
