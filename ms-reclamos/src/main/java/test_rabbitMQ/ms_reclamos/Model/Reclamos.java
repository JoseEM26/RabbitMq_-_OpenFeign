package test_rabbitMQ.ms_reclamos.Model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Generated;

import java.time.LocalDate;

@Data
@Entity
@Table(name = "Reclamos")
public class Reclamos {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idReclamo;
    private String DetalleReclamo;
    private LocalDate fechaReclamo;

}
