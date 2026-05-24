package test_rabbitMQ.ms_atencion.RabbitMq;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Clase de configuración de RabbitMQ para el microservicio de Despacho.
 * Define la Cola (Queue) de pedidos, el Exchange y la Routing Key necesarios
 * para recibir y procesar las compras/pedidos asíncronamente.
 */
@Configuration
public class RabbitMQConfig {

    /** Nombre de la cola donde el productor publica los pedidos */
    public static final String QUEUE = "pedido_queue";

    /** Nombre del Direct Exchange del sistema de pedidos */
    public static final String EXCHANGE = "pedido_exchange";

    /** Routing key para enrutar los pedidos a la cola de despacho */
    public static final String ROUTING_KEY = "pedido_routing_key";

    /**
     * Define la cola (Queue) durable en RabbitMQ.
     *
     * @return Una instancia de la clase Queue.
     */
    @Bean
    public Queue queue() {
        return new Queue(QUEUE, true);
    }

    /**
     * Define el Direct Exchange.
     *
     * @return Una instancia de la clase DirectExchange.
     */
    @Bean
    public DirectExchange exchange() {
        return new DirectExchange(EXCHANGE);
    }

    /**
     * Vincula la cola de pedidos con el exchange utilizando la clave de enrutamiento especificada.
     *
     * @param queue Cola inyectada.
     * @param exchange Exchange inyectado.
     * @return El Binding correspondiente.
     */
    @Bean
    public Binding binding(Queue queue, DirectExchange exchange) {
        return BindingBuilder
                .bind(queue)
                .to(exchange)
                .with(ROUTING_KEY);
    }

    /**
     * Configura el convertidor de mensajes de Spring AMQP con Jackson 2.
     * Permite deserializar de forma automática el payload JSON a un objeto DTO de Pedido.
     *
     * @return Un objeto MessageConverter de tipo Jackson2JsonMessageConverter.
     */
    @Bean
    public MessageConverter messageConverter() {
        return new JacksonJsonMessageConverter();
    }

    /**
     * Configura la plantilla RabbitTemplate inyectándole el convertidor JSON configurado anteriormente.
     *
     * @param cf Fábrica de conexiones de RabbitMQ gestionada por Spring.
     * @return La plantilla RabbitTemplate configurada.
     */
    @Bean
    public RabbitTemplate rabbitTemplate(ConnectionFactory cf) {
        RabbitTemplate template = new RabbitTemplate(cf);
        template.setMessageConverter(messageConverter());
        return template;
    }
}




