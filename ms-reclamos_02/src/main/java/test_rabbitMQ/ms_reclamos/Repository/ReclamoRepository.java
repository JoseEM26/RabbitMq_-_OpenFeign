package test_rabbitMQ.ms_reclamos.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import test_rabbitMQ.ms_reclamos.Model.Reclamo;

@Repository
public interface ReclamoRepository extends JpaRepository<Reclamo,Integer> {
}
