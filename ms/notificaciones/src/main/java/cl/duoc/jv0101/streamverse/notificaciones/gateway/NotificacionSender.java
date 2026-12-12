package cl.duoc.jv0101.streamverse.notificaciones.gateway;

/**
 * Puerto de salida hacia el proveedor externo de entrega física de
 * notificaciones. Una implementación de producción se integra con un
 * proveedor externo de correo o push.
 */
public interface NotificacionSender {

    void enviar(String canal, Long usuarioId, String asunto, String mensaje);
}
