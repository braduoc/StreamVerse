package cl.duoc.jv0101.streamverse.notificaciones;

import com.amazonaws.services.lambda.runtime.Context;
import com.amazonaws.services.lambda.runtime.LambdaLogger;
import java.util.Map;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class NotificacionHandlerTest {

    @Test
    void handleRequestProcesaEventoDeEventBridge() {
        NotificacionHandler handler = new NotificacionHandler();

        Map<String, Object> detail = Map.of(
                "tipo", "ESTRENO",
                "usuarioId", 1,
                "canal", "EMAIL",
                "asunto", "Nuevo estreno",
                "mensaje", "Ya disponible"
        );
        Map<String, Object> eventoEventBridge = Map.of("detail", detail);

        Context context = mock(Context.class);
        LambdaLogger logger = mock(LambdaLogger.class);
        when(context.getLogger()).thenReturn(logger);

        Map<String, Object> resultado = handler.handleRequest(eventoEventBridge, context);

        assertThat(resultado.get("status")).isEqualTo("ok");
        assertThat(resultado.get("tipo")).isEqualTo("ESTRENO");
    }

    @Test
    void handleRequestAceptaPayloadPlano() {
        NotificacionHandler handler = new NotificacionHandler();

        Map<String, Object> eventoPlano = Map.of(
                "tipo", "SUSCRIPCION_CANCELADA",
                "usuarioId", 2,
                "canal", "EMAIL"
        );

        Map<String, Object> resultado = handler.handleRequest(eventoPlano, null);

        assertThat(resultado.get("usuarioId")).isEqualTo(2);
    }
}
