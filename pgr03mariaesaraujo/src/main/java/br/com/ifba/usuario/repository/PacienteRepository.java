package br.com.ifba.usuario.repository;

import br.com.ifba.usuario.entity.Paciente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PacienteRepository extends JpaRepository<Paciente, String> {

    Paciente findByEmail(String email);
}
