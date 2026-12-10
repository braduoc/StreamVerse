package cl.duoc.jv0101.streamverse.catalogo.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import cl.duoc.jv0101.streamverse.catalogo.model.Resena;

public interface ResenaRepository extends JpaRepository<Resena, Long> {

    List<Resena> findByContenidoId(Long contenidoId);
}
