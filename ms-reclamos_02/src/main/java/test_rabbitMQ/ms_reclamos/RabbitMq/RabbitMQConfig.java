package test_rabbitMQ.ms_reclamos.RabbitMq;


import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;

/**
 * Clase de configuración de RabbitMQ para el microservicio de Pedidos (Productor).
 * Configura la Cola (Queue), el Direct Exchange, el Binding
 * y el conversor de mensajes en formato JSON utilizando Jackson 2.
 */
@Configuration
public class RabbitMQConfig {
    /** Nombre de la cola de pedidos */
    public static final String QUEUE_NAME = "pedido_queue";

    /** Nombre del Direct Exchange para la mensajería de pedidos */
    public static final String EXCHANGE_NAME = "pedido_exchange";

    /** Clave de enrutamiento para direccionar los pedidos a la cola */
    public static final String ROUTING_KEY = "pedido_routing_key";

    /**
     * Define el bean del convertidor de mensajes con Jackson 2.
     * Permite serializar automáticamente el objeto Pedido a JSON al publicarlo en la cola.
     *
     * @return Una instancia de Jackson2JsonMessageConverter.
     */
    @Bean
    public JacksonJsonMessageConverter jsonMessageConverter() {
        return new JacksonJsonMessageConverter();
    }

    /**
     * Configura la plantilla RabbitTemplate con el convertidor JSON configurado anteriormente.
     *
     * @param connectionFactory Fábrica de conexiones de RabbitMQ gestionada por Spring Boot.
     * @return El RabbitTemplate configurado.
     */
    @Bean
    public RabbitTemplate rabbitTemplate(ConnectionFactory connectionFactory) {
        RabbitTemplate template = new RabbitTemplate(connectionFactory);
        template.setMessageConverter(jsonMessageConverter());
        return template;
    }

    /**
     * Define la cola (Queue) durable de pedidos en RabbitMQ.
     *
     * @return La Queue durable.
     */
    @Bean
    public Queue queue() {
        return new Queue(QUEUE_NAME, true);
    }

    /**
     * Define el Direct Exchange para los pedidos.
     *
     * @return El DirectExchange configurado.
     */
    @Bean
    public DirectExchange exchange() {
        return new DirectExchange(EXCHANGE_NAME);
    }

    /**
     * Define la vinculación (Binding) que asocia la cola con el Exchange
     * utilizando la clave de enrutamiento (Routing Key) configurada.
     *
     * @param queue Cola inyectada.
     * @param exchange Exchange inyectado.
     * @return El Binding correspondiente.
     */
    @Bean
    public Binding binding(Queue queue, DirectExchange exchange) {
        return BindingBuilder.bind(queue).to(exchange).with(ROUTING_KEY);
    }
}

