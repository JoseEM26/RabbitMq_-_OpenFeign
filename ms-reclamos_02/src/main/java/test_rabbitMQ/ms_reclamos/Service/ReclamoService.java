package test_rabbitMQ.ms_reclamos.Service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import test_rabbitMQ.ms_reclamos.Model.Reclamo;
import test_rabbitMQ.ms_reclamos.RabbitMq.MensajeProductor;
import test_rabbitMQ.ms_reclamos.Repository.ReclamoRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ReclamoService {

    private final ReclamoRepository reclamoRepository;
    private final MensajeProductor mensajeProductor;

    public List<Reclamo> listarReclamo(){
        return reclamoRepository.findAll();

    }

    public Reclamo createReclamo(Reclamo reclamo){
        Reclamo reclamo1=reclamoRepository.save(reclamo);
        mensajeProductor.enviarMensaje(reclamo1);

        return reclamo1;
    }

}
