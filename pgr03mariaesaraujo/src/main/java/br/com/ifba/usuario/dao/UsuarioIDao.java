package br.com.ifba.usuario.dao;

import br.com.ifba.usuario.entity.Usuario;
import java.util.List;

public interface UsuarioIDao {

    void save(Usuario usuario);

    void update(Usuario usuario);

    void delete(Usuario usuario);

    Usuario findById(String cpf);

    List<Usuario> findAll();

    Usuario findByLogin(String login);
    
    default boolean existsByLogin(String login) {
        return findByLogin(login) != null;
    }
}

