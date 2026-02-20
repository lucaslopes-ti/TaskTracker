package com.portfolio.tasktracker.model;

import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;
import jakarta.validation.constraints.NotBlank;

/**
 * Superclasse que demonstra o conceito de Herança em POO.
 */
@MappedSuperclass
public abstract class Pessoa {

    @NotBlank(message = "O nome é obrigatório")
    @Column(nullable = false, length = 100)
    protected String nome;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
}
