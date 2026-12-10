package cl.duoc.jv0101.streamverse.notificaciones;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import cl.duoc.jv0101.streamverse.notificaciones.gateway.NotificacionSender;
import cl.duoc.jv0101.streamverse.notificaciones.model.EventoNotificacion;
import cl.duoc.jv0101.streamverse.notificaciones.service.NotificacionService;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class NotificacionServiceTest {

    @Mock
    private NotificacionSender sender;

    @InjectMocks
    private NotificacionService service;

    @Test
    void procesarEstrenoEnviaPorCanalYAsuntoIndicados() {
        EventoNotificacion evento = new EventoNotificacion(
                "ESTRENO", 1L, "PUSH", "Nuevo estreno", "Ya disponible");

        service.procesarEvento(evento);

        verify(sender).enviar("PUSH", 1L, "Nuevo estreno", "Ya disponible");
    }

    @Test
    void procesarEventoSinCanalUsaEmailPorDefecto() {
        EventoNotificacion evento = new EventoNotificacion(
                "SUSCRIPCION_ACTIVADA", 2L, null, null, null);

        service.procesarEvento(evento);

        verify(sender).enviar(eq("EMAIL"), eq(2L), eq("Tu suscripción está activa"),
                eq("Ya puedes disfrutar todo el catálogo."));
    }

    @Test
    void procesarEventoSinUsuarioLanzaExcepcion() {
        EventoNotificacion evento = new EventoNotificacion("ESTRENO", null, "EMAIL", "x", "y");

        assertThatThrownBy(() -> service.procesarEvento(evento))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void procesarEventoConTipoInvalidoLanzaExcepcion() {
        EventoNotificacion evento = new EventoNotificacion("DESCONOCIDO", 1L, "EMAIL", "x", "y");

        assertThatThrownBy(() -> service.procesarEvento(evento))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void procesarEventoNuloLanzaExcepcion() {
        assertThatThrownBy(() -> service.procesarEvento(null))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
