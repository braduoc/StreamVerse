package cl.duoc.jv0101.streamverse.catalogo.service;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import cl.duoc.jv0101.streamverse.catalogo.model.Contenido;
import cl.duoc.jv0101.streamverse.catalogo.model.Resena;
import cl.duoc.jv0101.streamverse.catalogo.repository.ContenidoRepository;
import cl.duoc.jv0101.streamverse.catalogo.repository.ResenaRepository;

@Service
public class ResenaService {

    private final ResenaRepository resenaRepository;
    private final ContenidoRepository contenidoRepository;

    public ResenaService(ResenaRepository resenaRepository, ContenidoRepository contenidoRepository) {
        this.resenaRepository = resenaRepository;
        this.contenidoRepository = contenidoRepository;
    }

    @Transactional(readOnly = true)
    public List<Resena> findByContenido(Long contenidoId) {
        return resenaRepository.findByContenidoId(contenidoId);
    }

    @Transactional
    public Optional<Resena> create(Long contenidoId, Resena resena) {
        return contenidoRepository.findById(contenidoId).map(contenido -> {
            contenido.addResena(resena);
            Contenido guardado = contenidoRepository.save(contenido);
            return guardado.getResenas().get(guardado.getResenas().size() - 1);
        });
    }

    @Transactional
    public boolean delete(Long contenidoId, Long resenaId) {
        return resenaRepository.findById(resenaId)
                .filter(r -> r.getContenido().getId().equals(contenidoId))
                .map(r -> {
                    resenaRepository.delete(r);
                    return true;
                }).orElse(false);
    }
}
