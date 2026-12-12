package cl.duoc.jv0101.streamverse.notificaciones;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.QueueBuilder;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.beans.factory.annotation.Qualifier;

@Configuration
public class RabbitEventConfig {

    @Bean
    TopicExchange streamverseEventsExchange() {
        return new TopicExchange("streamverse.events", true, false);
    }

    @Bean
    DirectExchange streamverseDeadLetterExchange() {
        return new DirectExchange("streamverse.dlx", true, false);
    }

    @Bean
    Queue notificacionesQueue() {
        return QueueBuilder.durable("streamverse.notificaciones.suscripciones")
                .deadLetterExchange("streamverse.dlx")
                .deadLetterRoutingKey("notificaciones.suscripciones.dead")
                .build();
    }

    @Bean
    Queue notificacionesDeadLetterQueue() {
        return QueueBuilder.durable("streamverse.notificaciones.suscripciones.dlq").build();
    }

    @Bean
    Binding notificacionesBinding(@Qualifier("notificacionesQueue") Queue notificacionesQueue,
            TopicExchange streamverseEventsExchange) {
        return BindingBuilder.bind(notificacionesQueue)
                .to(streamverseEventsExchange)
                .with("suscripciones.#");
    }

    @Bean
    Binding notificacionesDeadLetterBinding(
            @Qualifier("notificacionesDeadLetterQueue") Queue notificacionesDeadLetterQueue,
            DirectExchange streamverseDeadLetterExchange) {
        return BindingBuilder.bind(notificacionesDeadLetterQueue)
                .to(streamverseDeadLetterExchange)
                .with("notificaciones.suscripciones.dead");
    }
}
