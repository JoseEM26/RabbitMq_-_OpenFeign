package test_rabbitMQ.ms_atencion.RabbitMq;


import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;
import test_rabbitMQ.ms_atencion.DTO.ReclamoDTO;
import test_rabbitMQ.ms_atencion.Model.Atencion;
import test_rabbitMQ.ms_atencion.Service.AtencionService;

@Component
@RequiredArgsConstructor
public class MensajeConsumidor {

    private final AtencionService atencionService;

    @RabbitListener(queues = RabbitMQConfig.QUEUE)
    public void recibirPedido(ReclamoDTO reclamoDTO) {

        System.out.println("📩 MENSAJE RECIBIDO DESDE RABBITMQ");

        Atencion atencion = new Atencion();
        atencion.setDetalleAtencion(reclamoDTO.getDetalleReclamo());
        atencion.setIdReclamo(reclamoDTO.getIdReclamo());

        atencionService.createAtencion(atencion);

        System.out.println("💾 GUARDADO EN BD DESPACHO");
    }
}