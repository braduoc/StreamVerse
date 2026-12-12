package cl.duoc.jv0101.streamverse.reproduccion.service;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import cl.duoc.jv0101.streamverse.reproduccion.messaging.RabbitReproduccionPublisher;
import cl.duoc.jv0101.streamverse.reproduccion.model.Reproduccion;
import cl.duoc.jv0101.streamverse.reproduccion.repository.ReproduccionRepository;

@Service
public class ReproduccionService {

    private final ReproduccionRepository repository;
    private final RabbitReproduccionPublisher eventoPublisher;

    public ReproduccionService(ReproduccionRepository repository, RabbitReproduccionPublisher eventoPublisher) {
        this.repository = repository;
        this.eventoPublisher = eventoPublisher;
    }

    public List<Reproduccion> findAll() {
        return repository.findAll();
    }

    public Optional<Reproduccion> findById(Long id) {
        return repository.findById(id);
    }

    public Reproduccion create(Reproduccion recurso) {
        Reproduccion guardada = repository.save(recurso);
        eventoPublisher.publicarProgreso(guardada);
        return guardada;
    }

    public Optional<Reproduccion> update(Long id, Reproduccion datos) {
        return repository.findById(id).map(existente -> {
            existente.setUsuarioId(datos.getUsuarioId());
            existente.setContenidoId(datos.getContenidoId());
            existente.setProgresoSegundos(datos.getProgresoSegundos());
            existente.setGenero(datos.getGenero());
            existente.setEstado(datos.getEstado());
            return repository.save(existente);
        });
    }

    public boolean delete(Long id) {
        return repository.findById(id).map(existente -> {
            repository.delete(existente);
            return true;
        }).orElse(false);
    }
}
