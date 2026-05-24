package test_rabbitMQ.ms_reclamos.Controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import test_rabbitMQ.ms_reclamos.Model.Reclamos;
import test_rabbitMQ.ms_reclamos.Service.ReclamoService;

import java.util.List;

@RestController
@RequestMapping("/api/reclamos")
@RequiredArgsConstructor
public class ReclamoController {

    private final ReclamoService reclamoService;

    @GetMapping
    public ResponseEntity<List<Reclamos>> listarReclamos() {

        List<Reclamos> lista = reclamoService.listarReclamos();

        if (lista == null || lista.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(lista);
    }

    @PostMapping
    public ResponseEntity<Reclamos> crearReclamo(@RequestBody Reclamos reclamo) {

        Reclamos nuevoReclamo = reclamoService.createReclamo(reclamo);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(nuevoReclamo);
    }
}