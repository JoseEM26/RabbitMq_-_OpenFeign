package com.FeignProject.universidad.Curso.Feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(url = "http://localhost:8081/materia",name = "Materia")
public interface ClienteMateria {

    @GetMapping("/{id}")
    MateriaFeign buscarById(@PathVariable Integer id);

}
