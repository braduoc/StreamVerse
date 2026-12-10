package cl.duoc.jv0101.streamverse.notificaciones.gateway;

/**
 * Puerto de salida hacia el proveedor externo de entrega física de
 * notificaciones. En AWS, la implementación real llama a Amazon SES
 * (correo) o Firebase Cloud Messaging vía Amazon SNS (push).
 * Ver entrega/c4/C4-1-Contexto.png ("Servidor de correo y push").
 */
public interface NotificacionSender {

    void enviar(String canal, Long usuarioId, String asunto, String mensaje);
}
