package cl.duoc.jv0101.streamverse.recomendaciones.repository;

import java.util.List;
import org.springframework.stereotype.Repository;
import cl.duoc.jv0101.streamverse.recomendaciones.model.AfinidadGenero;

@Repository
public class JpaRecomendacionRepository implements RecomendacionRepository {

    private final AfinidadJpaRepository repository;

    public JpaRecomendacionRepository(AfinidadJpaRepository repository) {
        this.repository = repository;
    }

    @Override
    public void registrarInteraccion(Long usuarioId, String genero) {
        if (genero == null || genero.isBlank()) {
            return;
        }
        AfinidadGenero afinidad = repository.findByUsuarioIdAndGenero(usuarioId, genero)
                .orElseGet(() -> new AfinidadGenero(usuarioId, genero, 0));
        afinidad.setFrecuencia(afinidad.getFrecuencia() + 1);
        repository.save(afinidad);
    }

    @Override
    public List<String> topGeneros(Long usuarioId, int cantidad) {
        return repository.findByUsuarioIdOrderByFrecuenciaDesc(usuarioId).stream()
                .limit(cantidad)
                .map(AfinidadGenero::getGenero)
                .toList();
    }
}
