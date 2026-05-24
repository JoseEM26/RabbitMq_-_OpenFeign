package test_rabbitMQ.ms_atencion.Controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import test_rabbitMQ.ms_atencion.Model.Atencion;
import test_rabbitMQ.ms_atencion.Service.AtencionService;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class AtencionController {

    private final AtencionService atencionService;

    @GetMapping
    public ResponseEntity<List<Atencion>> listarAtencion(){
        return  ResponseEntity.ok(atencionService.listarAtencion());
    }

    @PostMapping
    public ResponseEntity<Atencion> createAtencion(@RequestBody Atencion atencion){
        return ResponseEntity.ok(atencionService.createAtencion(atencion));
    }

}
