package escolaSpring.Escola.teste.services;

import escolaSpring.Escola.teste.entities.Materia;
import escolaSpring.Escola.teste.repositories.MateriaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MateriaService {

    @Autowired
    private MateriaRepository materiaRepository;

    public List<Materia> findAll(){

        return materiaRepository.findAll();
    }
    public Materia findById(Long id){
        Optional<Materia> obj = materiaRepository.findById(id);
        return obj.get();
    }

}
