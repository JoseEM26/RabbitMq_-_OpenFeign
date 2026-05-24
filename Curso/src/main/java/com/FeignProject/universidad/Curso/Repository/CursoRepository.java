package com.FeignProject.universidad.Curso.Repository;

import com.FeignProject.universidad.Curso.Model.Curso;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CursoRepository extends JpaRepository<Curso,Integer> {
}
