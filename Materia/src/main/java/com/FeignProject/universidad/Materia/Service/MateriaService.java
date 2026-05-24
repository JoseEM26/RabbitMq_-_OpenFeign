package com.FeignProject.universidad.Materia.Service;

import com.FeignProject.universidad.Materia.Model.Materia;
import com.FeignProject.universidad.Materia.Repository.MateriaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MateriaService {

    private final MateriaRepository materiaRepository;

    public List<Materia> listarMateria(){
        return materiaRepository.findAll();
    }
    public Materia buscarById(Integer id){
        return materiaRepository.findById(id).orElse(null);
    }

    public Materia createMateria(Materia materia){
        return materiaRepository.save(materia);
    }
}
