package cl.duoc.jv0101.streamverse.analitica;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import cl.duoc.jv0101.streamverse.analitica.model.EventoAudiencia;
import cl.duoc.jv0101.streamverse.analitica.repository.MetricaRepository;
import cl.duoc.jv0101.streamverse.analitica.service.AnaliticaService;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AnaliticaServiceTest {

    @Mock
    private MetricaRepository repository;

    @InjectMocks
    private AnaliticaService service;

    @Test
    void procesarEventoValidoRegistraYRetornaConteo() {
        EventoAudiencia evento = new EventoAudiencia(1L, 10L, "Drama", "en_progreso", 30, null);
        when(repository.contarPorContenido(10L)).thenReturn(5L);

        long total = service.procesarEvento(evento);

        verify(repository).registrarEvento(any());
        assertThat(total).isEqualTo(5L);
        assertThat(evento.getTimestamp()).isNotBlank();
    }

    @Test
    void procesarEventoRespetaTimestampExistente() {
        EventoAudiencia evento = new EventoAudiencia(1L, 10L, "Drama", "completado", 300, "2026-01-01T00:00:00Z");

        service.procesarEvento(evento);

        assertThat(evento.getTimestamp()).isEqualTo("2026-01-01T00:00:00Z");
    }

    @Test
    void procesarEventoSinUsuarioLanzaExcepcion() {
        EventoAudiencia evento = new EventoAudiencia(null, 10L, "Drama", "en_progreso", 30, null);

        assertThatThrownBy(() -> service.procesarEvento(evento))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void procesarEventoSinContenidoLanzaExcepcion() {
        EventoAudiencia evento = new EventoAudiencia(1L, null, "Drama", "en_progreso", 30, null);

        assertThatThrownBy(() -> service.procesarEvento(evento))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void procesarEventoNuloLanzaExcepcion() {
        assertThatThrownBy(() -> service.procesarEvento(null))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
