package com.FeignProject.universidad.Curso.Model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Entity
@Table(name = "Curso")
@Data
public class Curso {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idCurso;
    private Integer idMateria;
    private String detalleCurso;

    private LocalDate fechaCurso;

}
