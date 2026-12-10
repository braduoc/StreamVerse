package cl.duoc.jv0101.streamverse.analitica;

import com.amazonaws.services.lambda.runtime.Context;
import com.amazonaws.services.lambda.runtime.LambdaLogger;
import java.util.Map;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class AnaliticaHandlerTest {

    @Test
    void handleRequestProcesaEventoDeEventBridge() {
        AnaliticaHandler handler = new AnaliticaHandler();

        Map<String, Object> detail = Map.of(
                "usuarioId", 1,
                "contenidoId", 10,
                "genero", "Drama",
                "estado", "en_progreso",
                "progresoSegundos", 30
        );
        Map<String, Object> eventoEventBridge = Map.of("detail", detail);

        Context context = mock(Context.class);
        LambdaLogger logger = mock(LambdaLogger.class);
        when(context.getLogger()).thenReturn(logger);

        Map<String, Object> resultado = handler.handleRequest(eventoEventBridge, context);

        assertThat(resultado.get("status")).isEqualTo("ok");
        assertThat(resultado.get("contenidoId")).isEqualTo(10);
        assertThat(resultado.get("totalEventosContenido")).isEqualTo(1L);
    }

    @Test
    void handleRequestAceptaPayloadPlanoYAcumulaConteo() {
        AnaliticaHandler handler = new AnaliticaHandler();

        Map<String, Object> evento1 = Map.of("usuarioId", 1, "contenidoId", 20);
        Map<String, Object> evento2 = Map.of("usuarioId", 2, "contenidoId", 20);

        handler.handleRequest(evento1, null);
        Map<String, Object> resultado = handler.handleRequest(evento2, null);

        assertThat(resultado.get("totalEventosContenido")).isEqualTo(2L);
    }
}
