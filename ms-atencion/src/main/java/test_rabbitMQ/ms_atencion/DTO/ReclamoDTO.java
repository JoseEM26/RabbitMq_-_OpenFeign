package test_rabbitMQ.ms_atencion.DTO;


import lombok.Data;

import java.time.LocalDate;

@Data
public class ReclamoDTO {
    private Integer idReclamo;
    private String DetalleReclamo;
    private LocalDate fechaReclamo;
}
