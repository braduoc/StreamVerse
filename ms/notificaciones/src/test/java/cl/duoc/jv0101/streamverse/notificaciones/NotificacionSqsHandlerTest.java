package cl.duoc.jv0101.streamverse.notificaciones;

import com.amazonaws.services.lambda.runtime.Context;
import com.amazonaws.services.lambda.runtime.LambdaLogger;
import com.amazonaws.services.lambda.runtime.events.SQSEvent;
import com.amazonaws.services.lambda.runtime.events.SQSEvent.SQSMessage;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class NotificacionSqsHandlerTest {

    private SQSMessage mensaje(String id, String body) {
        SQSMessage m = new SQSMessage();
        m.setMessageId(id);
        m.setBody(body);
        return m;
    }

    private Context contextoMock() {
        Context context = mock(Context.class);
        LambdaLogger logger = mock(LambdaLogger.class);
        when(context.getLogger()).thenReturn(logger);
        return context;
    }

    @Test
    void procesaMensajeValidoSinFallos() {
        NotificacionSqsHandler handler = new NotificacionSqsHandler();

        String body = "{\"tipo\":\"SUSCRIPCION_ACTIVADA\",\"usuarioId\":10,\"canal\":\"EMAIL\","
                + "\"asunto\":\"Tu suscripción está activa\",\"mensaje\":\"Plan Premium activo\"}";
        SQSEvent event = new SQSEvent();
        event.setRecords(List.of(mensaje("msg-1", body)));

        Map<String, Object> resultado = handler.handleRequest(event, contextoMock());

        @SuppressWarnings("unchecked")
        List<Map<String, String>> fallidos = (List<Map<String, String>>) resultado.get("batchItemFailures");
        assertThat(fallidos).isEmpty();
    }

    @Test
    void reportaSoloElMensajeMalformadoComoFallido() {
        NotificacionSqsHandler handler = new NotificacionSqsHandler();

        String bodyValido = "{\"tipo\":\"SUSCRIPCION_ACTIVADA\",\"usuarioId\":10,\"canal\":\"EMAIL\"}";
        String bodyInvalido = "{ esto no es json valido";

        SQSEvent event = new SQSEvent();
        event.setRecords(List.of(
                mensaje("msg-ok", bodyValido),
                mensaje("msg-malo", bodyInvalido)
        ));

        Map<String, Object> resultado = handler.handleRequest(event, contextoMock());

        @SuppressWarnings("unchecked")
        List<Map<String, String>> fallidos = (List<Map<String, String>>) resultado.get("batchItemFailures");
        assertThat(fallidos).hasSize(1);
        assertThat(fallidos.get(0)).containsEntry("itemIdentifier", "msg-malo");
    }
}
