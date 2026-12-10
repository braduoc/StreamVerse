package cl.duoc.jv0101.streamverse.analitica.repository;

import java.util.List;
import cl.duoc.jv0101.streamverse.analitica.model.EventoAudiencia;

/**
 * Abstracción de escritura del data lake de audiencia. En AWS corresponde
 * a un PUT de objeto en S3 (particionado por fecha), consultable después
 * con Amazon Athena. Aquí se implementa en memoria para el esqueleto local
 * y las pruebas.
 */
public interface MetricaRepository {

    void registrarEvento(EventoAudiencia evento);

    List<EventoAudiencia> obtenerEventos();

    long contarPorContenido(Long contenidoId);
}
