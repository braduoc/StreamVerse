package cl.duoc.jv0101.streamverse.notificaciones;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;
import cl.duoc.jv0101.streamverse.notificaciones.model.EventoNotificacion;
import cl.duoc.jv0101.streamverse.notificaciones.service.NotificacionService;

@Component
public class NotificacionEventListener {

    private final ObjectMapper objectMapper;
    private final NotificacionService service;

    public NotificacionEventListener(ObjectMapper objectMapper, NotificacionService service) {
        this.objectMapper = objectMapper;
        this.service = service;
    }

    @RabbitListener(queues = "streamverse.notificaciones.suscripciones")
    public void recibir(String payload) throws Exception {
        EventoNotificacion evento = objectMapper.readValue(payload, EventoNotificacion.class);
        service.procesarEvento(evento);
    }
}
