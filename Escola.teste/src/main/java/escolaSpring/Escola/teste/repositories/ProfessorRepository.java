package escolaSpring.Escola.teste.repositories;

import escolaSpring.Escola.teste.entities.Professor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProfessorRepository extends JpaRepository<Professor, Long> {
}
