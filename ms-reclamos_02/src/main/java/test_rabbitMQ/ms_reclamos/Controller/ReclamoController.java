package test_rabbitMQ.ms_reclamos.Controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import test_rabbitMQ.ms_reclamos.Model.Reclamo;
import test_rabbitMQ.ms_reclamos.Service.ReclamoService;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class ReclamoController {

    private final ReclamoService reclamoService;

    @GetMapping
    private ResponseEntity<List<Reclamo>> listarReclamo(){
        return ResponseEntity.ok(reclamoService.listarReclamo());
    }

    @PostMapping
    private ResponseEntity<Reclamo> createReclamo(@RequestBody Reclamo reclamo){
        return ResponseEntity.ok(reclamoService.createReclamo(reclamo));
    }

}
