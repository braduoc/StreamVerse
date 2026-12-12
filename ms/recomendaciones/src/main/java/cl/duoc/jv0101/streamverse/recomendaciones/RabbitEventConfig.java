package cl.duoc.jv0101.streamverse.recomendaciones;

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
    Queue recomendacionesQueue() {
        return QueueBuilder.durable("streamverse.recomendaciones.reproduccion")
                .deadLetterExchange("streamverse.dlx")
                .deadLetterRoutingKey("recomendaciones.reproduccion.dead")
                .build();
    }

    @Bean
    Queue recomendacionesDeadLetterQueue() {
        return QueueBuilder.durable("streamverse.recomendaciones.reproduccion.dlq").build();
    }

    @Bean
    Binding recomendacionesBinding(@Qualifier("recomendacionesQueue") Queue recomendacionesQueue,
            TopicExchange streamverseEventsExchange) {
        return BindingBuilder.bind(recomendacionesQueue)
                .to(streamverseEventsExchange)
                .with("reproduccion.progreso");
    }

    @Bean
    Binding recomendacionesDeadLetterBinding(
            @Qualifier("recomendacionesDeadLetterQueue") Queue recomendacionesDeadLetterQueue,
            DirectExchange streamverseDeadLetterExchange) {
        return BindingBuilder.bind(recomendacionesDeadLetterQueue)
                .to(streamverseDeadLetterExchange)
                .with("recomendaciones.reproduccion.dead");
    }
}
