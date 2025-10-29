package escolaSpring.Escola.teste.controllers;

import escolaSpring.Escola.teste.entities.Departamento;
import escolaSpring.Escola.teste.services.DepartamentoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(value = "/Departamento")
public class DepartamentoController {
    
    @Autowired
    private DepartamentoService departamentoService;
    
    @Autowired
    public ResponseEntity<List<Departamento>> findAll() {
        List<Departamento> list = departamentoService.findAll();
        return ResponseEntity.ok().body(list);
    }
    
    @GetMapping(value = "/{id}")
    public ResponseEntity<Departamento> findById(@PathVariable Long id){
        Departamento obj = departamentoService.findById(id);
        return ResponseEntity.ok().body(obj);
    }
    
}
