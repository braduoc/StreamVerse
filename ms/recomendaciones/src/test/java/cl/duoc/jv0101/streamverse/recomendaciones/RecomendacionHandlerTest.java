package cl.duoc.jv0101.streamverse.recomendaciones;

import com.amazonaws.services.lambda.runtime.Context;
import com.amazonaws.services.lambda.runtime.LambdaLogger;
import java.util.Map;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class RecomendacionHandlerTest {

    @Test
    void handleRequestProcesaEventoDeEventBridgeYDevuelveRecomendaciones() {
        RecomendacionHandler handler = new RecomendacionHandler();

        Map<String, Object> detail = Map.of(
                "usuarioId", 1,
                "contenidoId", 10,
                "genero", "Ciencia ficción",
                "progresoSegundos", 120,
                "estado", "en_progreso"
        );
        Map<String, Object> eventoEventBridge = Map.of("detail", detail);

        Context context = mock(Context.class);
        LambdaLogger logger = mock(LambdaLogger.class);
        when(context.getLogger()).thenReturn(logger);

        Map<String, Object> resultado = handler.handleRequest(eventoEventBridge, context);

        assertThat(resultado.get("status")).isEqualTo("ok");
        assertThat(resultado).containsKey("recomendaciones");
    }

    @Test
    void handleRequestAceptaPayloadPlanoSinEnvoltorioDetail() {
        RecomendacionHandler handler = new RecomendacionHandler();

        Map<String, Object> eventoPlano = Map.of(
                "usuarioId", 2,
                "contenidoId", 20,
                "genero", "Pop",
                "progresoSegundos", 15,
                "estado", "en_progreso"
        );

        Map<String, Object> resultado = handler.handleRequest(eventoPlano, null);

        assertThat(resultado.get("usuarioId")).isEqualTo(2);
    }
}
