package cl.duoc.jv0101.streamverse.analitica.repository;

import java.util.Collections;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import cl.duoc.jv0101.streamverse.analitica.model.EventoAudiencia;

/**
 * Implementación en memoria de {@link MetricaRepository}, representando el
 * "bucket" de eventos que en AWS sería S3 (data lake, ver
 * entrega/infraestructura/Infra-AWS.png), consultado luego con Athena.
 */
public class InMemoryMetricaRepository implements MetricaRepository {

    private final List<EventoAudiencia> eventos = new CopyOnWriteArrayList<>();

    @Override
    public void registrarEvento(EventoAudiencia evento) {
        eventos.add(evento);
    }

    @Override
    public List<EventoAudiencia> obtenerEventos() {
        return Collections.unmodifiableList(eventos);
    }

    @Override
    public long contarPorContenido(Long contenidoId) {
        return eventos.stream()
                .filter(e -> contenidoId != null && contenidoId.equals(e.getContenidoId()))
                .count();
    }
}
