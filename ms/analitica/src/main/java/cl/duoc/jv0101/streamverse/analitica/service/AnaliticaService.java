package cl.duoc.jv0101.streamverse.analitica.service;

import cl.duoc.jv0101.streamverse.analitica.model.EventoAudiencia;
import cl.duoc.jv0101.streamverse.analitica.repository.MetricaRepository;
import org.springframework.stereotype.Service;

/**
 * Lógica de negocio de analítica de audiencia: valida el evento, completa
 * el timestamp si falta y lo persiste en PostgreSQL. No frena ni
 * condiciona la operación de venta/reproducción (consistencia eventual,
 * RNF de escalabilidad de datos).
 */
@Service
public class AnaliticaService {

    private final MetricaRepository repository;

    public AnaliticaService(MetricaRepository repository) {
        this.repository = repository;
    }

    public long procesarEvento(EventoAudiencia evento) {
        if (evento == null || evento.getUsuarioId() == null || evento.getContenidoId() == null) {
            throw new IllegalArgumentException("El evento debe incluir usuarioId y contenidoId");
        }
        evento.completarTimestampSiFalta();
        repository.registrarEvento(evento);
        return repository.contarPorContenido(evento.getContenidoId());
    }
}
