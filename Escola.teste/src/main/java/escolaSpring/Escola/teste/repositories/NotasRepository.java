package escolaSpring.Escola.teste.repositories;

import escolaSpring.Escola.teste.entities.Notas;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NotasRepository extends JpaRepository<Notas, Long> {
}
