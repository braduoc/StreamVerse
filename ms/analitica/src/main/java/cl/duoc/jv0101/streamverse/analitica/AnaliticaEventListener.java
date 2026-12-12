package cl.duoc.jv0101.streamverse.analitica;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;
import cl.duoc.jv0101.streamverse.analitica.model.EventoAudiencia;
import cl.duoc.jv0101.streamverse.analitica.service.AnaliticaService;

@Component
public class AnaliticaEventListener {

    private final ObjectMapper objectMapper;
    private final AnaliticaService service;

    public AnaliticaEventListener(ObjectMapper objectMapper, AnaliticaService service) {
        this.objectMapper = objectMapper;
        this.service = service;
    }

    @RabbitListener(queues = "streamverse.analitica.reproduccion")
    public void recibir(String payload) throws Exception {
        EventoAudiencia evento = objectMapper.readValue(payload, EventoAudiencia.class);
        service.procesarEvento(evento);
    }
}
