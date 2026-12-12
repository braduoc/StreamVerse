package cl.duoc.jv0101.streamverse.suscripciones.messaging;

import org.springframework.amqp.core.TopicExchange;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitEventConfig {

    @Bean
    TopicExchange streamverseEventsExchange() {
        return new TopicExchange("streamverse.events", true, false);
    }
}
