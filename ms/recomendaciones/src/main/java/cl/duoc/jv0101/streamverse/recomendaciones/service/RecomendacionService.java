package cl.duoc.jv0101.streamverse.recomendaciones.service;

import java.util.List;
import cl.duoc.jv0101.streamverse.recomendaciones.model.EventoReproduccion;
import cl.duoc.jv0101.streamverse.recomendaciones.repository.RecomendacionRepository;
import org.springframework.stereotype.Service;

/**
 * Lógica de negocio de recomendaciones, aislada del transporte para poder
 * probarse con JUnit/Mockito sin infraestructura real.
 */
@Service
public class RecomendacionService {

    private static final int TOP_N = 3;

    private final RecomendacionRepository repository;

    public RecomendacionService(RecomendacionRepository repository) {
        this.repository = repository;
    }

    /**
     * Registra la interacción del evento de reproducción y devuelve las
     * recomendaciones (top géneros) actualizadas para ese usuario.
     */
    public List<String> procesarEvento(EventoReproduccion evento) {
        if (evento == null || evento.getUsuarioId() == null) {
            throw new IllegalArgumentException("El evento debe incluir usuarioId");
        }
        repository.registrarInteraccion(evento.getUsuarioId(), evento.getGenero());
        return repository.topGeneros(evento.getUsuarioId(), TOP_N);
    }
}
