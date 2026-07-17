package dev.gabriel.notificacao_barber.config;

import org.springframework.amqp.core.Queue;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    public static final String FILA_AGENDAMENTO_CRIADO = "agendamento.criado";

    @Bean
    public Queue filaAgendamentoCriado() {
        return new Queue(FILA_AGENDAMENTO_CRIADO, true);
    }
    @Bean
    public Jackson2JsonMessageConverter messageConverter() {
        return new Jackson2JsonMessageConverter();
    }
}