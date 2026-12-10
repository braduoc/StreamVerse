package cl.duoc.jv0101.streamverse.recomendaciones.repository;

import java.util.List;

/**
 * Abstracción de persistencia del historial de afinidad por género.
 * En este esqueleto se implementa en memoria; en AWS correspondería a S3
 * (data lake) o DynamoDB, según el volumen de lectura/escritura.
 */
public interface RecomendacionRepository {

    void registrarInteraccion(Long usuarioId, String genero);

    List<String> topGeneros(Long usuarioId, int cantidad);
}
