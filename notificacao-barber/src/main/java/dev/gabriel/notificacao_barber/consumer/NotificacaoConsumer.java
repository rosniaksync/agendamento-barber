package dev.gabriel.notificacao_barber.consumer;

import dev.gabriel.notificacao_barber.config.RabbitMQConfig;
import dev.gabriel.notificacao_barber.dto.AgendamentoCriadoEventDto;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class NotificacaoConsumer {

    @RabbitListener(queues = RabbitMQConfig.FILA_AGENDAMENTO_CRIADO)
    public void processarAgendamentoCriado(AgendamentoCriadoEventDto eventDto) {
        System.out.println("Enviando e-mail de confirmação para: " + eventDto.nomeCliente());
        System.out.println("Agendamento com: " + eventDto.nomeProfissional() + " na data: " + eventDto.dataHora());
        System.out.println("Serviços: " + eventDto.servicos());
    }
}
