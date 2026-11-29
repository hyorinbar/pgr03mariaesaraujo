package br.com.ifba.usuario.repository;

import br.com.ifba.usuario.entity.Psicologo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PsicologoRepository extends JpaRepository<Psicologo, String> {

    Psicologo findByCrp(String crp);
}

