package test_rabbitMQ.ms_reclamos.Service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import test_rabbitMQ.ms_reclamos.Model.Reclamos;
import test_rabbitMQ.ms_reclamos.RabbitMq.MensajeProductor;
import test_rabbitMQ.ms_reclamos.Repository.ReclamoRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ReclamoService {

    private final ReclamoRepository reclamoRepository;
    private final MensajeProductor mensajeProductor;


    public List<Reclamos> listarReclamos(){
        List<Reclamos> reclamosList= reclamoRepository.findAll();
        if(reclamosList.isEmpty()){
            return null;
        }
        return reclamosList;
    }

    public Reclamos createReclamo(Reclamos reclamo){
        mensajeProductor.enviarMensaje(reclamo);
        System.out.println("Se creo en la cola");
        return reclamoRepository.save(reclamo);
    }

}
