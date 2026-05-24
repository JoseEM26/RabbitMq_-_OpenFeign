package com.FeignProject.universidad.Materia.Repository;

import com.FeignProject.universidad.Materia.Model.Materia;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MateriaRepository extends JpaRepository<Materia,Integer> {
}
