package casacultura.repositories;

import casacultura.models.Bilet;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BiletRepository extends JpaRepository<Bilet, Integer> {
}
