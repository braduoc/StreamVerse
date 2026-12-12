package cl.duoc.jv0101.streamverse.analitica.repository;

import java.util.List;
import cl.duoc.jv0101.streamverse.analitica.model.EventoAudiencia;

/**
 * Abstracción de persistencia de eventos de audiencia.
 */
public interface MetricaRepository {

    void registrarEvento(EventoAudiencia evento);

    List<EventoAudiencia> obtenerEventos();

    long contarPorContenido(Long contenidoId);
}
