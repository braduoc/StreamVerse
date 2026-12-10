package cl.duoc.jv0101.streamverse.catalogo.service;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import cl.duoc.jv0101.streamverse.catalogo.model.Contenido;
import cl.duoc.jv0101.streamverse.catalogo.repository.ContenidoRepository;

@Service
public class ContenidoService {

    private final ContenidoRepository repository;

    public ContenidoService(ContenidoRepository repository) {
        this.repository = repository;
    }

    public List<Contenido> findAll() {
        return repository.findAll();
    }

    public Optional<Contenido> findById(Long id) {
        return repository.findById(id);
    }

    public Contenido create(Contenido recurso) {
        return repository.save(recurso);
    }

    public Optional<Contenido> update(Long id, Contenido datos) {
        return repository.findById(id).map(existente -> {
            existente.setTitulo(datos.getTitulo());
            existente.setGenero(datos.getGenero());
            existente.setTipo(datos.getTipo());
            existente.setAnio(datos.getAnio());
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
