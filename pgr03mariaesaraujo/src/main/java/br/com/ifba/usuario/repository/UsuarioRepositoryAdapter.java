package br.com.ifba.usuario.repository;

import br.com.ifba.usuario.dao.UsuarioIDao;
import br.com.ifba.usuario.entity.Usuario;
import java.util.List;
import org.springframework.stereotype.Repository;

@Repository
public class UsuarioRepositoryAdapter implements UsuarioIDao {

    private final UsuarioRepository repositorio;

    public UsuarioRepositoryAdapter(UsuarioRepository repositorio) {
        this.repositorio = repositorio;
    }

    @Override
    public void save(Usuario usuario) {
        repositorio.save(usuario);
    }

    @Override
    public void update(Usuario usuario) {
        repositorio.save(usuario);
    }

    @Override
    public void delete(Usuario usuario) {
        repositorio.delete(usuario);
    }

    @Override
    public Usuario findById(String cpf) {
        return repositorio.findById(cpf).orElse(null);
    }

    @Override
    public List<Usuario> findAll() {
        return repositorio.findAll();
    }

    @Override
    public Usuario findByLogin(String login) {
        return repositorio.findByLogin(login);
    }
    
    @Override
    public boolean existsByLogin(String login) {
        return repositorio.existsByLogin(login);
    }
}