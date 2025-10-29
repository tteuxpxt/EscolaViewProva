package escolaSpring.Escola.teste.repositories;

import escolaSpring.Escola.teste.entities.Aluno;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AlunoRepository extends JpaRepository<Aluno, Long> {
}
