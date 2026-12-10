package cl.duoc.jv0101.streamverse.suscripciones.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import cl.duoc.jv0101.streamverse.suscripciones.model.Pago;

public interface PagoRepository extends JpaRepository<Pago, Long> {

    // Consulta derivada: Spring Data genera el SQL a partir del nombre del
    // metodo. Se apoya en la FK suscripcion_id definida por @ManyToOne.
    List<Pago> findBySuscripcionId(Long suscripcionId);
}
