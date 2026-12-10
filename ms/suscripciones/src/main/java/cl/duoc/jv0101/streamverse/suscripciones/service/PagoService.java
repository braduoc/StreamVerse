package cl.duoc.jv0101.streamverse.suscripciones.service;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import cl.duoc.jv0101.streamverse.suscripciones.model.Pago;
import cl.duoc.jv0101.streamverse.suscripciones.model.Suscripcion;
import cl.duoc.jv0101.streamverse.suscripciones.repository.PagoRepository;
import cl.duoc.jv0101.streamverse.suscripciones.repository.SuscripcionRepository;

/**
 * Servicio para el recurso anidado Pago (sub-recurso de Suscripcion).
 * Demuestra la relacion OneToMany/ManyToOne operando en ambos sentidos:
 * se valida que la suscripcion padre exista antes de crear el pago, y
 * se usa Suscripcion.addPago(...) para mantener sincronizada la coleccion.
 */
@Service
public class PagoService {

    private final PagoRepository pagoRepository;
    private final SuscripcionRepository suscripcionRepository;

    public PagoService(PagoRepository pagoRepository, SuscripcionRepository suscripcionRepository) {
        this.pagoRepository = pagoRepository;
        this.suscripcionRepository = suscripcionRepository;
    }

    @Transactional(readOnly = true)
    public List<Pago> findBySuscripcion(Long suscripcionId) {
        return pagoRepository.findBySuscripcionId(suscripcionId);
    }

    @Transactional
    public Optional<Pago> create(Long suscripcionId, Pago pago) {
        return suscripcionRepository.findById(suscripcionId).map(suscripcion -> {
            suscripcion.addPago(pago);
            // Gracias a cascade = CascadeType.ALL en Suscripcion.pagos,
            // guardar la suscripcion tambien persiste el pago nuevo.
            Suscripcion guardada = suscripcionRepository.save(suscripcion);
            return guardada.getPagos().get(guardada.getPagos().size() - 1);
        });
    }

    @Transactional
    public boolean delete(Long suscripcionId, Long pagoId) {
        return pagoRepository.findById(pagoId)
                .filter(p -> p.getSuscripcion().getId().equals(suscripcionId))
                .map(p -> {
                    pagoRepository.delete(p);
                    return true;
                }).orElse(false);
    }
}
