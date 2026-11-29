package br.com.ifba.usuario.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "psicologo")
@NoArgsConstructor
@AllArgsConstructor
public class Psicologo extends Usuario {

    @Getter
    @Setter
    @Column(name = "crp", nullable = false)
    private String crp;

    @Override
    public String getTipo() {
        return "Psicologo";
    }

    @Override
    public boolean autenticar(String login, String senha) {
        return super.autenticar(login, senha);
    }
}
