package cl.duoc.jv0101.streamverse.reproduccion.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import cl.duoc.jv0101.streamverse.reproduccion.model.Reproduccion;

public interface ReproduccionRepository extends JpaRepository<Reproduccion, Long> {
}
