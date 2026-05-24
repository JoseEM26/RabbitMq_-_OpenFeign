package test_rabbitMQ.ms_atencion.Model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Entity
@Data
@Table(name = "Atencion")
public class Atencion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idAtencion;

    private Integer idReclamo;

    private String detalleAtencion;

    private LocalDate fechaAtencion;
}
