
package br.com.ifba.usuario.service;

import br.com.ifba.usuario.dao.UsuarioIDao;
import br.com.ifba.usuario.entity.Usuario;
import br.com.ifba.usuario.exception.NegocioException;
import br.com.ifba.usuario.validar.ValidadorUsuario;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class UsuarioService implements UsuarioIService {

    private final UsuarioIDao usuarioDao;

    @Override
    public void save(Usuario usuario) {

        if (usuario.getLogin() == null || usuario.getLogin().trim().isEmpty()
                || usuario.getCpf() == null || usuario.getCpf().trim().isEmpty()
                || usuario.getDataNascimento() == null || usuario.getDataNascimento().trim().isEmpty()
                || usuario.getTel() == null || usuario.getTel().trim().isEmpty()
                || usuario.getEmail() == null || usuario.getEmail().trim().isEmpty()
                || usuario.getSenha() == null || usuario.getSenha().isEmpty()) {

            throw new NegocioException("Preencha todos os campos.");
        }

        if (ValidadorUsuario.contemPalavraProibida(usuario.getLogin())) {
            throw new NegocioException(
                    "O nome de usuário contém uma palavra proibida."
            );
        }

        if (!ValidadorUsuario.cpfValido(usuario.getCpf())) {
            throw new NegocioException("CPF inválido.");
        }

        if (!ValidadorUsuario.senhaForte(usuario.getSenha())) {
            throw new NegocioException(
                    "A senha deve possuir pelo menos 8 caracteres, "
                    + "uma letra maiúscula, uma letra minúscula e um número."
            );
        }

        if (usuarioDao.existsByLogin(usuario.getLogin())) {
            throw new NegocioException("Este login já está cadastrado.");
        }

        usuarioDao.save(usuario);
        log.info("Cadastro de usuário do tipo {} realizado com sucesso.",
                usuario.getClass().getSimpleName());
    }

    @Override
    public void save(Usuario usuario, String confirmarSenha) {

        if (!ValidadorUsuario.senhasConferem(
                usuario.getSenha(), confirmarSenha)) {

            throw new NegocioException("As senhas não coincidem.");
        }

        save(usuario);
    }

    @Override
    public void update(Usuario usuario) {

        if (usuario.getLogin() == null || usuario.getLogin().trim().isEmpty()
                || usuario.getEmail() == null || usuario.getEmail().trim().isEmpty()
                || usuario.getTel() == null || usuario.getTel().trim().isEmpty()) {

            throw new NegocioException("Preencha todos os campos.");
        }

        Usuario existente = usuarioDao.findByLogin(usuario.getLogin());

        if (existente != null
                && !existente.getCpf().equals(usuario.getCpf())) {

            throw new NegocioException(
                    "Este login já está cadastrado."
            );
        }

        usuarioDao.update(usuario);
        log.info("Atualização de usuário do tipo {} realizada com sucesso.",
                usuario.getClass().getSimpleName());
    }

    @Override
    public boolean autenticar(String login, String senha) {

        if (login == null || login.trim().isEmpty()
                || senha == null || senha.isEmpty()) {
            throw new NegocioException("Informe o login e a senha.");
        }

        Usuario usuario = usuarioDao.findByLogin(login);

        if (usuario == null) {
            return false;
        }

        return usuario.autenticar(login, senha);
    }

    @Override
    public void delete(Usuario usuario) {
        usuarioDao.delete(usuario);
        log.info("Exclusão de usuário do tipo {} realizada com sucesso.",
                usuario.getClass().getSimpleName());
    }

    @Override
    public Usuario findById(String cpf) {
        return usuarioDao.findById(cpf);
    }

    @Override
    public List<Usuario> findAll() {
        return usuarioDao.findAll();
    }

    @Override
    public Usuario findByLogin(String login) {
        return usuarioDao.findByLogin(login);
    }
}
