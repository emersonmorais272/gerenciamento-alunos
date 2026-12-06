package br.com.gerenciamento.service;

import br.com.gerenciamento.enums.Curso;
import br.com.gerenciamento.enums.Status;
import br.com.gerenciamento.enums.Turno;
import br.com.gerenciamento.model.Aluno;
import jakarta.validation.ConstraintViolationException;
import org.junit.*;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.List;
import java.util.NoSuchElementException;

@RunWith(SpringRunner.class)
@SpringBootTest
public class AlunoServiceTest {

    @Autowired
    private ServiceAluno serviceAluno;

    @Test
    public void getById() {
        Aluno aluno = new Aluno();
        aluno.setId(1L);
        aluno.setNome("Vinicius");
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("123456");
        this.serviceAluno.save(aluno);

        Aluno alunoRetorno = this.serviceAluno.getById(1L);
        Assert.assertTrue(alunoRetorno.getNome().equals("Vinicius"));
    }

    @Test(expected = NoSuchElementException.class)
    public void testDeleteById(){
        Aluno aluno = new Aluno();
        aluno.setId(1L);
        aluno.setNome("Vinicius");
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("123456");
        this.serviceAluno.save(aluno);

        this.serviceAluno.deleteById(aluno.getId());
        Aluno alunoRetorno = this.serviceAluno.getById(1L);
        Assert.assertNull(alunoRetorno);
    }

    @Test
    public void testFindAll(){
        List<Aluno> alunos;

        Aluno aluno = new Aluno();
        aluno.setId(1L);
        aluno.setNome("Vinicius");
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("123456");
        this.serviceAluno.save(aluno);

        Aluno alunoSegundo = new Aluno();
        alunoSegundo.setId(1L);
        alunoSegundo.setNome("Dalinar");
        alunoSegundo.setTurno(Turno.NOTURNO);
        alunoSegundo.setCurso(Curso.ADMINISTRACAO);
        alunoSegundo.setStatus(Status.INATIVO);
        alunoSegundo.setMatricula("335679");
        this.serviceAluno.save(alunoSegundo);

        alunos = serviceAluno.findAll();
        Assert.assertNotNull(alunos);
    }

    @Test
    public void testFindByStatusInativo(){
        List<Aluno> alunos;

        Aluno aluno = new Aluno();
        aluno.setId(1L);
        aluno.setNome("Vinicius");
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("123456");
        this.serviceAluno.save(aluno);

        Aluno alunoSegundo = new Aluno();
        alunoSegundo.setId(1L);
        alunoSegundo.setNome("Dalinar");
        alunoSegundo.setTurno(Turno.NOTURNO);
        alunoSegundo.setCurso(Curso.ADMINISTRACAO);
        alunoSegundo.setStatus(Status.INATIVO);
        alunoSegundo.setMatricula("335679");
        this.serviceAluno.save(alunoSegundo);

        alunos = serviceAluno.findByStatusInativo();
        Assert.assertEquals(1, alunos.size());
    }

    @Test
    public void testFindByNomeContainingIgnoreCase(){
        List<Aluno> alunos;
        Aluno aluno = new Aluno();
        aluno.setId(1L);
        aluno.setNome("ADOLIN KOLIN");
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.DIREITO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("123456");
        this.serviceAluno.save(aluno);

        Aluno alunoSegundo = new Aluno();
        alunoSegundo.setId(2L);
        alunoSegundo.setNome("Dalinar Kolin");
        alunoSegundo.setTurno(Turno.NOTURNO);
        alunoSegundo.setCurso(Curso.ADMINISTRACAO);
        alunoSegundo.setStatus(Status.INATIVO);
        alunoSegundo.setMatricula("335679");
        this.serviceAluno.save(alunoSegundo);

        Aluno alunoTerceiro = new Aluno();
        alunoTerceiro.setId(3L);
        alunoTerceiro.setNome("Kaladin Stormblessed");
        alunoTerceiro.setTurno(Turno.NOTURNO);
        alunoTerceiro.setCurso(Curso.ENFERMAGEM);
        alunoTerceiro.setStatus(Status.ATIVO);
        alunoTerceiro.setMatricula("335679");
        this.serviceAluno.save(alunoTerceiro);

        alunos = serviceAluno.findByNomeContainingIgnoreCase("kolin");
        Assert.assertEquals(2, alunos.size());
    }

    @Test
    public void salvarSemNome() {
        Aluno aluno = new Aluno();
        aluno.setId(1L);
        aluno.setTurno(Turno.NOTURNO);
        aluno.setCurso(Curso.ADMINISTRACAO);
        aluno.setStatus(Status.ATIVO);
        aluno.setMatricula("123456");
        Assert.assertThrows(ConstraintViolationException.class, () -> {
                this.serviceAluno.save(aluno);});
    }
}