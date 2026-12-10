package cl.duoc.jv0101.streamverse.analitica;

import com.amazonaws.services.lambda.runtime.Context;
import com.amazonaws.services.lambda.runtime.RequestHandler;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.Map;
import cl.duoc.jv0101.streamverse.analitica.model.EventoAudiencia;
import cl.duoc.jv0101.streamverse.analitica.repository.InMemoryMetricaRepository;
import cl.duoc.jv0101.streamverse.analitica.repository.MetricaRepository;
import cl.duoc.jv0101.streamverse.analitica.service.AnaliticaService;

/**
 * Punto de entrada Lambda de ms-analitica.
 *
 * Disparador: Amazon EventBridge, regla "streamverse.reproduccion"
 * (fan-out: mismo evento que consumen ms-recomendaciones y
 * ms-notificaciones, cada uno con su propia responsabilidad).
 *
 * Persistencia real en AWS: S3 (data lake) + consultas con Amazon Athena.
 * Ver entrega/c4/C4-3-FlujoDinamico.png, pasos 12-14.
 */
public class AnaliticaHandler implements RequestHandler<Map<String, Object>, Map<String, Object>> {

    private final ObjectMapper objectMapper = new ObjectMapper();
    private final MetricaRepository repository = new InMemoryMetricaRepository();
    private final AnaliticaService service = new AnaliticaService(repository);

    @Override
    public Map<String, Object> handleRequest(Map<String, Object> input, Context context) {
        Object detailRaw = input.getOrDefault("detail", input);
        EventoAudiencia evento = objectMapper.convertValue(detailRaw, EventoAudiencia.class);

        if (context != null) {
            context.getLogger().log("Registrando evento de audiencia para contenido "
                    + evento.getContenidoId());
        }

        long totalParaContenido = service.procesarEvento(evento);

        return Map.of(
                "status", "ok",
                "contenidoId", evento.getContenidoId(),
                "totalEventosContenido", totalParaContenido
        );
    }
}
