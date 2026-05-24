package com.FeignProject.universidad.Materia.Model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "Materia")
@Data
public class Materia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idMateria;
    private String nombreMateria;

}
