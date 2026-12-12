package cl.duoc.jv0101.streamverse.analitica.repository;

import java.util.List;
import org.springframework.stereotype.Repository;
import cl.duoc.jv0101.streamverse.analitica.model.EventoAudiencia;

@Repository
public class MetricaRepositoryAdapter implements MetricaRepository {

    private final MetricaJpaRepository repository;

    public MetricaRepositoryAdapter(MetricaJpaRepository repository) {
        this.repository = repository;
    }

    @Override
    public void registrarEvento(EventoAudiencia evento) {
        repository.save(evento);
    }

    @Override
    public List<EventoAudiencia> obtenerEventos() {
        return repository.findAll();
    }

    @Override
    public long contarPorContenido(Long contenidoId) {
        return repository.countByContenidoId(contenidoId);
    }
}
