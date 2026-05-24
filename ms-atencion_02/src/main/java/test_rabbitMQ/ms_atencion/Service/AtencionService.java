package test_rabbitMQ.ms_atencion.Service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import test_rabbitMQ.ms_atencion.Model.Atencion;
import test_rabbitMQ.ms_atencion.Repository.AtencionRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AtencionService {

    private final AtencionRepository atencionRepository;

    public List<Atencion> listarAtencion(){
        return atencionRepository.findAll();
    }

    public Atencion createAtencion(Atencion atencion){
        return  atencionRepository.save(atencion);
    }

}
