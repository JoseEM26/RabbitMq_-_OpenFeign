package test_rabbitMQ.ms_atencion.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import test_rabbitMQ.ms_atencion.Model.Atencion;

@Repository
public interface AtencionRepository  extends JpaRepository<Atencion,Integer> {


}
