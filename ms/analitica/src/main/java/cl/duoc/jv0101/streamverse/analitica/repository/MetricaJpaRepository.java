package cl.duoc.jv0101.streamverse.analitica.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import cl.duoc.jv0101.streamverse.analitica.model.EventoAudiencia;

public interface MetricaJpaRepository extends JpaRepository<EventoAudiencia, Long> {

    long countByContenidoId(Long contenidoId);
}
