package test_rabbitMQ.ms_reclamos.RabbitMq;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MensajeProductor {
    @Autowired
    private RabbitTemplate rabbitTemplate;

    public void enviarMensaje(Object objeto) {
        rabbitTemplate.convertAndSend(RabbitMQConfig.EXCHANGE_NAME,
                RabbitMQConfig.ROUTING_KEY, objeto);
        System.out.println("Objeto: " + objeto + " enviado a RabbitMQ que es un Pedido");
    }
}

