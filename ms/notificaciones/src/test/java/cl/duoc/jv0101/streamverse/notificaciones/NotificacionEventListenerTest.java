package cl.duoc.jv0101.streamverse.notificaciones;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import cl.duoc.jv0101.streamverse.notificaciones.model.EventoNotificacion;
import cl.duoc.jv0101.streamverse.notificaciones.service.NotificacionService;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class NotificacionEventListenerTest {

    @Mock
    private NotificacionService service;

    @Test
    void recibeEventoJsonYLoProcesa() throws Exception {
        NotificacionEventListener listener = new NotificacionEventListener(new ObjectMapper(), service);

        listener.recibir("{\"tipo\":\"SUSCRIPCION_ACTIVADA\",\"usuarioId\":1}");

        verify(service).procesarEvento(any(EventoNotificacion.class));
    }
}
