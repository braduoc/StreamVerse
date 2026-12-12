package cl.duoc.jv0101.streamverse.analitica.config;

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
    Queue analiticaQueue() {
        return QueueBuilder.durable("streamverse.analitica.reproduccion")
                .deadLetterExchange("streamverse.dlx")
                .deadLetterRoutingKey("analitica.reproduccion.dead")
                .build();
    }

    @Bean
    Queue analiticaDeadLetterQueue() {
        return QueueBuilder.durable("streamverse.analitica.reproduccion.dlq").build();
    }

    @Bean
    Binding analiticaBinding(@Qualifier("analiticaQueue") Queue analiticaQueue,
            TopicExchange streamverseEventsExchange) {
        return BindingBuilder.bind(analiticaQueue)
                .to(streamverseEventsExchange)
                .with("reproduccion.progreso");
    }

    @Bean
    Binding analiticaDeadLetterBinding(@Qualifier("analiticaDeadLetterQueue") Queue analiticaDeadLetterQueue,
            DirectExchange streamverseDeadLetterExchange) {
        return BindingBuilder.bind(analiticaDeadLetterQueue)
                .to(streamverseDeadLetterExchange)
                .with("analitica.reproduccion.dead");
    }
}
