package com.FeignProject.universidad.Materia.Controller;

import com.FeignProject.universidad.Materia.Model.Materia;
import com.FeignProject.universidad.Materia.Service.MateriaService;
import feign.Response;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/materia")
@RequiredArgsConstructor
public class MateriaController {

    private final MateriaService materiaService;

    @GetMapping
    public ResponseEntity<List<Materia>> listarMateria(){
        return ResponseEntity.ok(materiaService.listarMateria());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Materia> buscarById(@PathVariable Integer id){
        return ResponseEntity.ok(materiaService.buscarById(id));
    }

    @PostMapping
    public ResponseEntity<Materia> createMateria(@RequestBody Materia materia){
        return ResponseEntity.ok(materiaService.createMateria(materia));
    }

}
