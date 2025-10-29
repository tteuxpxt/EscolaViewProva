package escolaSpring.Escola.teste.config;

import escolaSpring.Escola.teste.entities.*;
import escolaSpring.Escola.teste.repositories.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import java.util.Arrays;

@Configuration
@Profile("test")
public class TestConfig implements CommandLineRunner{

    @Autowired
    private AlunoRepository alunoRepository;

    @Autowired
    private DepartamentoRepository departamentoRepository;

    @Autowired
    private MateriaRepository materiaRepository;

    @Autowired
    private NotasRepository notasRepository;

    @Autowired
    private ProfessorRepository professorRepository;

    @Override
    public void run(String... args) throws Exception {

        Aluno al1 = new Aluno(null, "Luiz Otario", "123.133.311-65","10/10/2006","123321-01");
        Aluno al2 = new Aluno(null, "Matheus Soldado", "123.222.205-33","22/05/2006","123321-02");
        Aluno al3 = new Aluno(null, "Jorge Hades", "123.323.475-04","06/06/2006","123321-03");
        alunoRepository.saveAll(Arrays.asList(al1, al2, al3));

        Professor pf1 = new Professor(null, "Rivaldo Gutin", "123.432.762-67", "02/07/1978", "RivaldoGutin@gmail.com");
        Professor pf2 = new Professor(null, "Osvaldo Nascimento", "123.623.622-02", "04/09/1988", "OsvaldoNascimento@gmail.com");
        Professor pf3 = new Professor(null, "Roberto Winchester", "123.342.567-97", "28/01/1974", "Winchester@gmail.com");
        professorRepository.saveAll(Arrays.asList(pf1, pf2, pf3));

        Departamento dp1 = new Departamento(null, "Artes");
        Departamento dp2 = new Departamento(null, "Humanas");
        Departamento dp3 = new Departamento(null, "Exatas");
        departamentoRepository.saveAll(Arrays.asList(dp1, dp2, dp3));

        Materia mt1 = new Materia(null,"Portugues",200);
        Materia mt2 = new Materia(null,"Matematica",200);
        Materia mt3 = new Materia(null,"Artes",200);
        materiaRepository.saveAll(Arrays.asList(mt1, mt2 ,mt3));

        Notas nt1 = new Notas(null,8.0);
        Notas nt2 = new Notas(null,7.0);
        Notas nt3 = new Notas(null,6.5);
        Notas nt4 = new Notas(null,5.5);
        Notas nt5 = new Notas(null,7.8);
        Notas nt6 = new Notas(null,9.5);
        Notas nt7 = new Notas(null,4.5);
        Notas nt8 = new Notas(null,6.3);
        Notas nt9 = new Notas(null,7.2);
        notasRepository.saveAll(Arrays.asList(nt1, nt2, nt3, nt4 ,nt5, nt6, nt7, nt8, nt9));
    }
}
