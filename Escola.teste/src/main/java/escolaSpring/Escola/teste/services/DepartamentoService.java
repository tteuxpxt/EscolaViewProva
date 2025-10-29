package escolaSpring.Escola.teste.services;

import escolaSpring.Escola.teste.entities.Departamento;
import escolaSpring.Escola.teste.repositories.DepartamentoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DepartamentoService {
    
    @Autowired
    private DepartamentoRepository departamentoRepository;
    
    public List<Departamento> findAll(){
        
        return departamentoRepository.findAll();
    }
    public Departamento findById(Long id){
        Optional<Departamento> obj = departamentoRepository.findById(id);
        return obj.get();
    }
    
}
