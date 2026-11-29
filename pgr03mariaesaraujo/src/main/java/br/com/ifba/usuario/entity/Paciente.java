package br.com.ifba.usuario.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "paciente")
@NoArgsConstructor
public class Paciente extends Usuario {

    @Override
    public String getTipo() {
        return "Paciente";
    }

    @Override
    public boolean autenticar(String login, String senha) {
        return super.autenticar(login, senha);
    }
}
