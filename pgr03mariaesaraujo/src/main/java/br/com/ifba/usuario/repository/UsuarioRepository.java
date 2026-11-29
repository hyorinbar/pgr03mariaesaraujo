
package br.com.ifba.usuario.repository;

import br.com.ifba.usuario.entity.Usuario;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface UsuarioRepository extends JpaRepository<Usuario, String> {

    Usuario findByLogin(String login);

    boolean existsByLogin(String login);

    @Query("SELECT u FROM Usuario u WHERE u.genero = :genero AND u.email LIKE %:email% ORDER BY u.nome ASC")
    List<Usuario> buscarPorGeneroEEmail(
            @Param("genero") String genero,
            @Param("email") String email
    );
}

