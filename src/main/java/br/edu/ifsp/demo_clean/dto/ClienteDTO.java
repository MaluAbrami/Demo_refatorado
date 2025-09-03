package br.edu.ifsp.demo_clean.dto;

import jakarta.validation.constraints.NotNull;

public class ClienteDTO {
    private String nome;

    public ClienteDTO() {}

    public String getNome() { return this.nome; }
}
