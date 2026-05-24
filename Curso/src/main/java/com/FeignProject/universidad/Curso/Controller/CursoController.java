package com.FeignProject.universidad.Curso.Controller;

import com.FeignProject.universidad.Curso.Feign.ClienteMateria;
import com.FeignProject.universidad.Curso.Model.Curso;
import com.FeignProject.universidad.Curso.Service.CursoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/curso")
@RequiredArgsConstructor
public class CursoController {
    private final ClienteMateria clienteMateria;
    private final CursoService cursoService;

    @GetMapping
    public ResponseEntity<List<Curso>> lsitarCurso(){
        return ResponseEntity.ok(cursoService.listarCurso());
    }

    @PostMapping
    public ResponseEntity<Curso> createCurso(@RequestBody Curso curso){

        if(clienteMateria.buscarById(curso.getIdMateria())==null){
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(cursoService.createCurso(curso));
    }

}
