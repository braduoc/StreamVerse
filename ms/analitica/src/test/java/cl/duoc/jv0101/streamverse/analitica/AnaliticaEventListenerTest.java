package cl.duoc.jv0101.streamverse.analitica;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import cl.duoc.jv0101.streamverse.analitica.model.EventoAudiencia;
import cl.duoc.jv0101.streamverse.analitica.service.AnaliticaService;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class AnaliticaEventListenerTest {

    @Mock
    private AnaliticaService service;

    @Test
    void recibeEventoJsonYLoProcesa() throws Exception {
        AnaliticaEventListener listener = new AnaliticaEventListener(new ObjectMapper(), service);

        listener.recibir("{\"usuarioId\":1,\"contenidoId\":2}");

        verify(service).procesarEvento(any(EventoAudiencia.class));
    }
}
