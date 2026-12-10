package cl.duoc.jv0101.streamverse.recomendaciones;

import com.amazonaws.services.lambda.runtime.Context;
import com.amazonaws.services.lambda.runtime.RequestHandler;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.List;
import java.util.Map;
import cl.duoc.jv0101.streamverse.recomendaciones.model.EventoReproduccion;
import cl.duoc.jv0101.streamverse.recomendaciones.repository.InMemoryRecomendacionRepository;
import cl.duoc.jv0101.streamverse.recomendaciones.repository.RecomendacionRepository;
import cl.duoc.jv0101.streamverse.recomendaciones.service.RecomendacionService;

/**
 * Punto de entrada Lambda de ms-recomendaciones.
 *
 * Disparador: Amazon EventBridge, regla "streamverse.reproduccion" (evento
 * de progreso de reproducción publicado por ms-reproduccion).
 *
 * Ver entrega/c4/C4-2-Contenedores.png y docs/02_Contrato_Evento.md.
 */
public class RecomendacionHandler implements RequestHandler<Map<String, Object>, Map<String, Object>> {

    private final ObjectMapper objectMapper = new ObjectMapper();
    private final RecomendacionRepository repository = new InMemoryRecomendacionRepository();
    private final RecomendacionService service = new RecomendacionService(repository);

    @Override
    public Map<String, Object> handleRequest(Map<String, Object> input, Context context) {
        // El evento de EventBridge trae el payload de negocio dentro de "detail".
        Object detailRaw = input.getOrDefault("detail", input);
        EventoReproduccion evento = objectMapper.convertValue(detailRaw, EventoReproduccion.class);

        if (context != null) {
            context.getLogger().log("Procesando evento de reproducción para usuario "
                    + evento.getUsuarioId());
        }

        List<String> recomendaciones = service.procesarEvento(evento);

        return Map.of(
                "status", "ok",
                "usuarioId", evento.getUsuarioId(),
                "recomendaciones", recomendaciones
        );
    }
}
