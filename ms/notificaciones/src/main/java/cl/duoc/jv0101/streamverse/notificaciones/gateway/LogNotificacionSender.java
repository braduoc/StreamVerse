package cl.duoc.jv0101.streamverse.notificaciones.gateway;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Component;

/**
 * Implementación de referencia para el esqueleto local: registra el envío
 * en memoria/log en vez de llamar a un proveedor externo. Se reemplaza por un
 * adaptador real sin tocar NotificacionService (bajo
 * acoplamiento entre lógica de negocio y proveedor externo).
 */
@Component
public class LogNotificacionSender implements NotificacionSender {

    private final List<String> enviados = new ArrayList<>();

    @Override
    public void enviar(String canal, Long usuarioId, String asunto, String mensaje) {
        String registro = "[" + canal + "] usuario=" + usuarioId + " asunto=\"" + asunto + "\"";
        enviados.add(registro);
        System.out.println("Notificación enviada -> " + registro);
    }

    public List<String> getEnviados() {
        return enviados;
    }
}
