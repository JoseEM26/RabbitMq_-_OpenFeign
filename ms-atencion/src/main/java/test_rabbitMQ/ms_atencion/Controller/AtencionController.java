package test_rabbitMQ.ms_atencion.Controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import test_rabbitMQ.ms_atencion.Model.Atencion;
import test_rabbitMQ.ms_atencion.Service.AtencionService;

import java.util.List;

@RestController
@RequestMapping("/api/atencion")
@RequiredArgsConstructor
public class AtencionController {

    private final AtencionService atencionService;

    @GetMapping
    public ResponseEntity<List<Atencion>> listarAtencion() {

        List<Atencion> lista = atencionService.listarAtencion();

        if (lista.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(lista);
    }

    @PostMapping
    public ResponseEntity<Atencion> crearAtencion(@RequestBody Atencion atencion) {

        Atencion nuevaAtencion = atencionService.createAtencion(atencion);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(nuevaAtencion);
    }
}