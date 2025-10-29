package escolaSpring.Escola.teste.services;

import escolaSpring.Escola.teste.entities.Professor;
import escolaSpring.Escola.teste.repositories.ProfessorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProfessorService {

    @Autowired
    private ProfessorRepository professorRepository;

    public List<Professor> findAll(){

        return professorRepository.findAll();
    }
    public Professor findById(Long id){
        Optional<Professor> obj = professorRepository.findById(id);
        return obj.get();
    }

}
