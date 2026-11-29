package br.com.ifba.usuario.entity;

import br.com.ifba.infrastructure.entity.PersistenceEntity;
import br.com.ifba.usuario.interfaces.Autenticavel;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import java.util.List;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@NoArgsConstructor
@ToString(exclude = "senha")
@EqualsAndHashCode(exclude = "senha", callSuper = false)
@Inheritance(strategy = InheritanceType.TABLE_PER_CLASS)
public class Usuario extends PersistenceEntity implements Autenticavel {

    @Getter
    @Setter
    @Column(name = "login", nullable = false)
    private String login;

    @Getter
    @Setter
    private String nome;

    @Getter
    @Setter
    @Column(name = "genero", nullable = false)
    private String genero;

    @Getter
    @Setter
    @Column(name = "data_nascimento", nullable = false)
    private String dataNascimento;

    @Getter
    @Setter
    @Column(name = "telefone")
    private String tel;

    @Getter
    @Setter
    @Column(name = "email", nullable = false)
    private String email;

    @Getter
    @Setter
    @Column(name = "senha", nullable = false)
    private String senha;

    public boolean autenticar(String login, String senha) {
        return this.login.equals(login) && this.senha.equals(senha);
    }

    public boolean realizarLogin(Autenticavel usuario, String login, String senha) {
        return usuario.autenticar(login, senha);
    }

    public Usuario(String login, String cpf, String genero, String dataNascimento,
            String tel, String email, String senha) {
        this.login = login;
        this.cpf = cpf;
        this.genero = genero;
        this.dataNascimento = dataNascimento;
        this.tel = tel;
        this.email = email;
        this.senha = senha;
    }

    public Usuario(String login, String cpf, String genero, String dataNascimento,
            String tel, String email, String senha,
            List<Perfil> perfis, List<Vinculo> vinculos) {
        this.login = login;
        this.cpf = cpf;
        this.genero = genero;
        this.dataNascimento = dataNascimento;
        this.tel = tel;
        this.email = email;
        this.senha = senha;
    }

    public String getTipo() {
        return "Usuario";
    }
}
