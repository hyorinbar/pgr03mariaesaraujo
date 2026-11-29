package br.com.ifba.usuario.repository;

import br.com.ifba.usuario.dao.PacienteIDao;
import br.com.ifba.usuario.entity.Paciente;
import java.util.List;
import org.springframework.stereotype.Repository;

@Repository
public class PacienteRepositoryAdapter implements PacienteIDao {

    private final PacienteRepository repositorio;

    public PacienteRepositoryAdapter(PacienteRepository repositorio) {
        this.repositorio = repositorio;
    }

    @Override
    public void save(Paciente paciente) {
        repositorio.save(paciente);
    }

    @Override
    public void update(Paciente paciente) {
        repositorio.save(paciente);
    }

    @Override
    public void delete(Paciente paciente) {
        repositorio.delete(paciente);
    }

    @Override
    public Paciente findById(String cpf) {
        return repositorio.findById(cpf).orElse(null);
    }

    @Override
    public List<Paciente> findAll() {
        return repositorio.findAll();
    }

    @Override
    public Paciente findByEmail(String email) {
        return repositorio.findByEmail(email);
    }
}
