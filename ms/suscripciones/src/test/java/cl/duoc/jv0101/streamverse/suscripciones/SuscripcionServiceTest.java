package cl.duoc.jv0101.streamverse.suscripciones;

import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import cl.duoc.jv0101.streamverse.suscripciones.messaging.SqsEventoPublisher;
import cl.duoc.jv0101.streamverse.suscripciones.model.Suscripcion;
import cl.duoc.jv0101.streamverse.suscripciones.repository.SuscripcionRepository;
import cl.duoc.jv0101.streamverse.suscripciones.service.SuscripcionService;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class SuscripcionServiceTest {

    @Mock
    private SuscripcionRepository repository;

    @Mock
    private SqsEventoPublisher eventoPublisher;

    @InjectMocks
    private SuscripcionService service;

    private Suscripcion recurso() {
        Suscripcion r = new Suscripcion();
        r.setId(1L);
        r.setUsuarioId(1L);
        r.setPlan("Premium");
        r.setEstado("activa");
        r.setFechaRenovacion("2026-09-25");
        return r;
    }

    @Test
    void listarRetornaTodos() {
        when(repository.findAll()).thenReturn(List.of(recurso()));
        assertThat(service.findAll()).hasSize(1);
    }

    @Test
    void buscarPorIdExistente() {
        when(repository.findById(1L)).thenReturn(Optional.of(recurso()));
        assertThat(service.findById(1L)).isPresent();
    }

    @Test
    void buscarPorIdInexistente() {
        when(repository.findById(9L)).thenReturn(Optional.empty());
        assertThat(service.findById(9L)).isEmpty();
    }

    @Test
    void crearGuarda() {
        when(repository.save(any())).thenReturn(recurso());
        assertThat(service.create(recurso()).getId()).isEqualTo(1L);
    }

    @Test
    void crearPublicaEventoEnSqs() {
        when(repository.save(any())).thenReturn(recurso());
        service.create(recurso());
        // IE18: cada alta de suscripcion debe publicar el evento
        // SuscripcionActivada hacia la cola (ver SqsEventoPublisher).
        verify(eventoPublisher).publicarSuscripcionActivada(any());
    }

    @Test
    void actualizarExistente() {
        Suscripcion datos = recurso();
        when(repository.findById(1L)).thenReturn(Optional.of(recurso()));
        when(repository.save(any())).thenAnswer(inv -> inv.getArgument(0));
        Optional<Suscripcion> resultado = service.update(1L, datos);
        assertThat(resultado).isPresent();
    }

    @Test
    void actualizarInexistente() {
        when(repository.findById(9L)).thenReturn(Optional.empty());
        assertThat(service.update(9L, recurso())).isEmpty();
    }

    @Test
    void eliminarExistente() {
        when(repository.findById(1L)).thenReturn(Optional.of(recurso()));
        assertThat(service.delete(1L)).isTrue();
        verify(repository).delete(any());
    }

    @Test
    void eliminarInexistente() {
        when(repository.findById(9L)).thenReturn(Optional.empty());
        assertThat(service.delete(9L)).isFalse();
    }
}
