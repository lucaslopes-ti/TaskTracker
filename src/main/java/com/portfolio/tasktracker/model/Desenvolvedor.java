package com.portfolio.tasktracker.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;

@Entity
@Table(name = "desenvolvedor")
public class Desenvolvedor extends Pessoa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_desenvolvedor")
    private Long idDesenvolvedor;

    @Email(message = "E-mail inválido")
    @Column(unique = true, nullable = false, length = 100)
    private String email;

    @Column(length = 50)
    private String nivel; // Junior, Pleno, Senior

    public Desenvolvedor() {}

    public Long getIdDesenvolvedor() {
        return idDesenvolvedor;
    }

    public void setIdDesenvolvedor(Long idDesenvolvedor) {
        this.idDesenvolvedor = idDesenvolvedor;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getNivel() {
        return nivel;
    }

    public void setNivel(String nivel) {
        this.nivel = nivel;
    }
}
