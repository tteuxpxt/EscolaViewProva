package escolaSpring.Escola.teste.services;

import escolaSpring.Escola.teste.entities.Aluno;
import escolaSpring.Escola.teste.repositories.AlunoRepository;
import jdk.jfr.Category;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AlunoService {

    @Autowired
    private AlunoRepository alunoRepository;

    public List<Aluno> findAll(){

        return alunoRepository.findAll();
    }
    public Aluno findById(Long id){
        Optional<Aluno> obj = alunoRepository.findById(id);
        return obj.get();
    }

}
