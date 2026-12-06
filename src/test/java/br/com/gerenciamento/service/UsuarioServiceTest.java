package br.com.gerenciamento.service;

import br.com.gerenciamento.exception.EmailExistsException;
import br.com.gerenciamento.model.Usuario;
import br.com.gerenciamento.util.Util;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.Objects;

@RunWith(SpringRunner.class)
@SpringBootTest
public class UsuarioServiceTest {

    Usuario usuario;

    @Autowired
    private ServiceUsuario serviceUsuario;

    @Test (expected = br.com.gerenciamento.exception.EmailExistsException.class)
    public void testEmailExistsException() throws Exception {
        usuario = new Usuario();
        usuario.setId(1L);
        usuario.setUser("Emerson");
        usuario.setEmail("emerson.maraujo@gmail.ufape.edu.br");
        usuario.setSenha("123456");
        serviceUsuario.salvarUsuario(this.usuario);

        Usuario novoUsuario = new Usuario();
        novoUsuario.setId(2L);
        novoUsuario.setUser("Kaladin");
        novoUsuario.setEmail("emerson.maraujo@gmail.ufape.edu.br");
        novoUsuario.setSenha("123456");
        serviceUsuario.salvarUsuario(novoUsuario);
    }

    @Test
    public void testSalvarUsuarioComSucesso() throws Exception {
        Usuario novoUsuario = new Usuario();
        novoUsuario.setUser("Shallan");
        novoUsuario.setEmail("Shallan@gmail.com");
        novoUsuario.setId(3L);
        novoUsuario.setSenha("193949277");

        serviceUsuario.salvarUsuario(novoUsuario);
        Usuario user = serviceUsuario.loginUser(novoUsuario.getUser(),Util.md5("193949277"));
        Assert.assertEquals(novoUsuario.getUser(), user.getUser());
    }

    @Test
    public void testLoginUserFalha() throws Exception {
        Usuario novoUsuario = new Usuario();
        novoUsuario.setUser("Kaladin");
        novoUsuario.setEmail("kaladin.login@ufape.edu.br");
        novoUsuario.setSenha("123456");


        serviceUsuario.salvarUsuario(novoUsuario);
        Usuario userLogado = serviceUsuario.loginUser(novoUsuario.getUser(), Util.md5("3235634"));

        Assert.assertSame(null, userLogado);
    }

    @Test
    public void testLoginUserComSucesso() throws Exception {
        Usuario novoUsuario = new Usuario();
        novoUsuario.setUser("Kaladin");
        novoUsuario.setEmail("kaladin.login@ufape.edu.br");
        novoUsuario.setSenha("123456");

        serviceUsuario.salvarUsuario(novoUsuario);
        Usuario userLogado = serviceUsuario.loginUser(novoUsuario.getUser(), Util.md5("123456"));

        Assert.assertEquals("Kaladin", userLogado.getUser());
    }

}
