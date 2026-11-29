package br.com.ifba.usuario.repository;

import br.com.ifba.usuario.entity.Usuario;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
public class UsuarioRepositoryTest {

    @Autowired
    private UsuarioRepository repository;

    @Test
    public void deveBuscarUsuariosPorGeneroEEmailOrdenadosPorNome() {
        Usuario usuario1 = new Usuario(
                "maria", "11111111111", "Feminino",
                "2000-05-10", "71999999999",
                "maria@email.com", "Maria123"
        );

        Usuario usuario2 = new Usuario(
                "ana", "22222222222", "Feminino",
                "2001-03-15", "71888888888",
                "ana@email.com", "Ana123"
        );

        Usuario usuario3 = new Usuario(
                "joao", "33333333333", "Masculino",
                "1999-08-20", "71777777777",
                "joao@email.com", "Joao123"
        );

        usuario1.setNome("Maria");
        usuario2.setNome("Ana");
        usuario3.setNome("João");

        repository.save(usuario1);
        repository.save(usuario2);
        repository.save(usuario3);

        List<Usuario> resultado
                = repository.buscarPorGeneroEEmail("Feminino", "email.com");

        assertEquals(2, resultado.size());
        assertEquals("ana", resultado.get(0).getLogin());
        assertEquals("maria", resultado.get(1).getLogin());
    }
}
