package escolaSpring.Escola.teste.services;

import escolaSpring.Escola.teste.entities.Notas;
import escolaSpring.Escola.teste.repositories.NotasRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class NotasService {

    @Autowired
    private NotasRepository notasRepository;

    public List<Notas> findAll(){

        return notasRepository.findAll();
    }
    public Notas findById(Long id){
        Optional<Notas> obj = notasRepository.findById(id);
        return obj.get();
    }

}
