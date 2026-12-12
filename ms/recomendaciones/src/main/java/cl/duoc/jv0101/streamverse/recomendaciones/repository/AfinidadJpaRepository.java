package cl.duoc.jv0101.streamverse.recomendaciones.repository;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import cl.duoc.jv0101.streamverse.recomendaciones.model.AfinidadGenero;

public interface AfinidadJpaRepository extends JpaRepository<AfinidadGenero, Long> {

    Optional<AfinidadGenero> findByUsuarioIdAndGenero(Long usuarioId, String genero);

    List<AfinidadGenero> findByUsuarioIdOrderByFrecuenciaDesc(Long usuarioId);
}
