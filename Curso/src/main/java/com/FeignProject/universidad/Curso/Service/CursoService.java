package com.FeignProject.universidad.Curso.Service;

import com.FeignProject.universidad.Curso.Feign.ClienteMateria;
import com.FeignProject.universidad.Curso.Model.Curso;
import com.FeignProject.universidad.Curso.Repository.CursoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CursoService {

    private final CursoRepository cursoRepository;
    public List<Curso> listarCurso(){
        return  cursoRepository.findAll();
    }

    public Curso createCurso(Curso curso){

        return  cursoRepository.save(curso);
    }

}
