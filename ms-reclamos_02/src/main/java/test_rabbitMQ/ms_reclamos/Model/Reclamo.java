package test_rabbitMQ.ms_reclamos.Model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Entity
@Data
@Table(name = "Reclamo")
public class Reclamo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idReclamo;

    private String detalleReclamo;

    private LocalDate fechaReclamo;
}
