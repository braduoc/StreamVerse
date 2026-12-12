package cl.duoc.jv0101.streamverse.recomendaciones;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import cl.duoc.jv0101.streamverse.recomendaciones.model.EventoReproduccion;
import cl.duoc.jv0101.streamverse.recomendaciones.service.RecomendacionService;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class RecomendacionEventListenerTest {

    @Mock
    private RecomendacionService service;

    @Test
    void recibeEventoJsonYLoProcesa() throws Exception {
        RecomendacionEventListener listener = new RecomendacionEventListener(new ObjectMapper(), service);

        listener.recibir("{\"usuarioId\":1,\"contenidoId\":2}");

        verify(service).procesarEvento(any(EventoReproduccion.class));
    }
}
