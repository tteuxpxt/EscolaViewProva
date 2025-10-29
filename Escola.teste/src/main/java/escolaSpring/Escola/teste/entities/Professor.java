package escolaSpring.Escola.teste.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "tb_professor")
public class Professor extends Pessoa implements Serializable {

    private String email;

    public Professor(Long id, String name, String cpf, String dataNascimento, String email) {
        super(id, name, cpf, dataNascimento);
        this.email = email;
    }

    @ManyToMany
    @JoinTable(
            name = "professor_materia",
            joinColumns = @JoinColumn(name = "professor_id"),
            inverseJoinColumns = @JoinColumn(name = "materia_id")
    )
    private List<Materia> materias = new ArrayList<>();

    @ManyToOne
    @JoinColumn(name = "departamento_id")
    private Departamento departamento;

    public Professor() {

    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
