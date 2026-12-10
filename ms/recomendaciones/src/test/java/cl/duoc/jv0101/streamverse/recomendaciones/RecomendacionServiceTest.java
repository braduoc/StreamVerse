package cl.duoc.jv0101.streamverse.recomendaciones;

import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import cl.duoc.jv0101.streamverse.recomendaciones.model.EventoReproduccion;
import cl.duoc.jv0101.streamverse.recomendaciones.repository.RecomendacionRepository;
import cl.duoc.jv0101.streamverse.recomendaciones.service.RecomendacionService;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class RecomendacionServiceTest {

    @Mock
    private RecomendacionRepository repository;

    @InjectMocks
    private RecomendacionService service;

    @Test
    void procesarEventoRegistraInteraccionYDevuelveTop() {
        EventoReproduccion evento = new EventoReproduccion(1L, 10L, "Ciencia ficción", 120, "en_progreso");
        when(repository.topGeneros(1L, 3)).thenReturn(List.of("Ciencia ficción", "Drama"));

        List<String> resultado = service.procesarEvento(evento);

        verify(repository).registrarInteraccion(1L, "Ciencia ficción");
        assertThat(resultado).containsExactly("Ciencia ficción", "Drama");
    }

    @Test
    void procesarEventoSinUsuarioLanzaExcepcion() {
        EventoReproduccion evento = new EventoReproduccion(null, 10L, "Drama", 30, "en_progreso");

        assertThatThrownBy(() -> service.procesarEvento(evento))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void procesarEventoNuloLanzaExcepcion() {
        assertThatThrownBy(() -> service.procesarEvento(null))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
