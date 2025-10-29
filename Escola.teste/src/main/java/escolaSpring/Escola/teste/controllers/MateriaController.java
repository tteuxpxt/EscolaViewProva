package escolaSpring.Escola.teste.controllers;

import escolaSpring.Escola.teste.entities.Materia;
import escolaSpring.Escola.teste.services.MateriaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(value = "/Materia")
public class MateriaController {

    @Autowired
    private MateriaService materiaService;

    @Autowired
    public ResponseEntity<List<Materia>> findAll() {
        List<Materia> list = materiaService.findAll();
        return ResponseEntity.ok().body(list);
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<Materia> findById(@PathVariable Long id){
        Materia obj = materiaService.findById(id);
        return ResponseEntity.ok().body(obj);
    }

}
