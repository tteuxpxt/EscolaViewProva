package escolaSpring.Escola.teste.repositories;

import escolaSpring.Escola.teste.entities.Materia;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MateriaRepository extends JpaRepository<Materia, Long> {
}
