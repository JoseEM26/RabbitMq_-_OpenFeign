package test_rabbitMQ.ms_reclamos.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import test_rabbitMQ.ms_reclamos.Model.Reclamos;

public interface ReclamoRepository extends JpaRepository<Reclamos,Integer> {
}
