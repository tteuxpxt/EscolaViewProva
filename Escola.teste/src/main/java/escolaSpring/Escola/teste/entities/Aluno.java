
package escolaSpring.Escola.teste.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "tb_aluno")
public class Aluno extends Pessoa implements Serializable {

    private String matricula;

    @OneToMany(mappedBy = "aluno")
    private List<Notas> notas = new ArrayList<>();

    public Aluno(){

        super();
    }

    public Aluno(Long id, String name, String cpf, String dataNascimento, String matricula) {
        super(id, name, cpf, dataNascimento);
        this.matricula = matricula;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }
}
