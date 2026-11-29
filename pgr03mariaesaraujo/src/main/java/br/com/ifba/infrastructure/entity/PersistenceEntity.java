package br.com.ifba.infrastructure.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;

@MappedSuperclass
public abstract class PersistenceEntity {

    @Id
    @Getter
    @Column(name = "cpf", nullable = false)
    public String cpf;

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }
}
