package cl.duoc.jv0101.streamverse.recomendaciones.repository;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

/**
 * Implementación en memoria de {@link RecomendacionRepository}, usada en el
 * esqueleto local y en las pruebas. En AWS se reemplaza por un adaptador
 * hacia S3 (data lake, ver entrega/infraestructura/Infra-AWS.png).
 */
public class InMemoryRecomendacionRepository implements RecomendacionRepository {

    private final Map<Long, Map<String, Integer>> afinidadPorUsuario = new ConcurrentHashMap<>();

    @Override
    public void registrarInteraccion(Long usuarioId, String genero) {
        if (genero == null || genero.isBlank()) {
            return;
        }
        afinidadPorUsuario
                .computeIfAbsent(usuarioId, id -> new ConcurrentHashMap<>())
                .merge(genero, 1, Integer::sum);
    }

    @Override
    public List<String> topGeneros(Long usuarioId, int cantidad) {
        Map<String, Integer> afinidad = afinidadPorUsuario.getOrDefault(usuarioId, Map.of());
        return afinidad.entrySet().stream()
                .sorted((a, b) -> b.getValue() - a.getValue())
                .limit(cantidad)
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());
    }
}
