package cl.duoc.jv0101.streamverse.recomendaciones.repository;

import java.util.List;

/**
 * Abstracción de persistencia del historial de afinidad por género.
 * La afinidad se persiste en PostgreSQL.
 */
public interface RecomendacionRepository {

    void registrarInteraccion(Long usuarioId, String genero);

    List<String> topGeneros(Long usuarioId, int cantidad);
}
