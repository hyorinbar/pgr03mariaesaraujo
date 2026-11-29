package br.com.ifba.usuario.repository;

import br.com.ifba.usuario.dao.PsicologoIDao;
import br.com.ifba.usuario.entity.Psicologo;
import java.util.List;
import org.springframework.stereotype.Repository;

@Repository
public class PsicologoRepositoryAdapter implements PsicologoIDao {

    private final PsicologoRepository repositorio;

    public PsicologoRepositoryAdapter(PsicologoRepository repositorio) {
        this.repositorio = repositorio;
    }

    @Override
    public void save(Psicologo psicologo) {
        repositorio.save(psicologo);
    }

    @Override
    public void update(Psicologo psicologo) {
        repositorio.save(psicologo);
    }

    @Override
    public void delete(Psicologo psicologo) {
        repositorio.delete(psicologo);
    }

    @Override
    public Psicologo findById(String cpf) {
        return repositorio.findById(cpf).orElse(null);
    }

    @Override
    public List<Psicologo> findAll() {
        return repositorio.findAll();
    }

    @Override
    public Psicologo findByCrp(String crp) {
        return repositorio.findByCrp(crp);
    }
}
