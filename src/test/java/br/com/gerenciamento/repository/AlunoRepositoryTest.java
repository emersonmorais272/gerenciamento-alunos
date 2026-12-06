package br.com.gerenciamento.repository;

import br.com.gerenciamento.enums.Curso;
import br.com.gerenciamento.enums.Status;
import br.com.gerenciamento.enums.Turno;
import br.com.gerenciamento.model.Aluno;
import jakarta.validation.ConstraintViolationException;
import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.List;

@RunWith(SpringRunner.class)
@SpringBootTest
public class AlunoRepositoryTest {

    @Autowired
    AlunoRepository alunoRepository;

    @Test(expected = ConstraintViolationException.class)
    public void testSaveNomeInvalido() {
        Aluno aluno = new Aluno();
        aluno.setId(1L);
        aluno.setNome("Sly");
        aluno.setTurno(Turno.MATUTINO);
        aluno.setCurso(Curso.BIOMEDICINA);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("12343346");
        this.alunoRepository.save(aluno);
    }

    @Test
    public void testBuscarNomeInvalido(){
        List<Aluno> alunos;
        alunos = alunoRepository.findByNomeContainingIgnoreCase("Renarim");

        Assert.assertEquals(0, alunos.size());
    }

    @Test
    public void testFindByIdAtivo(){
        List<Aluno> alunos;
        Aluno aluno = new Aluno();
        aluno.setId(1L);
        aluno.setNome("ADOLIN KOLIN");
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.DIREITO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("123456");
        this.alunoRepository.save(aluno);

        Aluno alunoSegundo = new Aluno();
        alunoSegundo.setId(2L);
        alunoSegundo.setNome("Dalinar Kolin");
        alunoSegundo.setTurno(Turno.NOTURNO);
        alunoSegundo.setCurso(Curso.ADMINISTRACAO);
        alunoSegundo.setStatus(Status.INATIVO);
        alunoSegundo.setMatricula("335679");
        this.alunoRepository.save(alunoSegundo);

        alunos = this.alunoRepository.findByStatusAtivo();
        Assert.assertEquals("ADOLIN KOLIN", alunos.get(0).getNome());
        Assert.assertEquals(1, alunos.size());
    }

    @Test
    public void testFindByIdAtivoFalha(){
        List<Aluno> alunos;
        Aluno aluno = new Aluno();
        aluno.setId(1L);
        aluno.setNome("ADOLIN KOLIN");
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.DIREITO);
        aluno.setStatus(Status.INATIVO);
        aluno.setMatricula("123456");
        this.alunoRepository.save(aluno);

        alunos = this.alunoRepository.findByStatusAtivo();
        Assert.assertEquals(0, alunos.size());
    }


}
