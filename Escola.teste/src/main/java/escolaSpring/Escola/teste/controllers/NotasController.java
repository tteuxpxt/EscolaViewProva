package escolaSpring.Escola.teste.controllers;

import escolaSpring.Escola.teste.entities.Notas;
import escolaSpring.Escola.teste.services.NotasService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(value = "/Notas")
public class NotasController {

    @Autowired
    private NotasService notasService;

    @Autowired
    public ResponseEntity<List<Notas>> findAll() {
        List<Notas> list = notasService.findAll();
        return ResponseEntity.ok().body(list);
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<Notas> findById(@PathVariable Long id){
        Notas obj = notasService.findById(id);
        return ResponseEntity.ok().body(obj);
    }

}
