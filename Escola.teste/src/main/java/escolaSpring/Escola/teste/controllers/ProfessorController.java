package escolaSpring.Escola.teste.controllers;

import escolaSpring.Escola.teste.entities.Professor;
import escolaSpring.Escola.teste.services.ProfessorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(value = "/Professor")
public class ProfessorController {

    @Autowired
    private ProfessorService professorService;

    @Autowired
    public ResponseEntity<List<Professor>> findAll() {
        List<Professor> list = professorService.findAll();
        return ResponseEntity.ok().body(list);
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<Professor> findById(@PathVariable Long id){
        Professor obj = professorService.findById(id);
        return ResponseEntity.ok().body(obj);
    }

}
