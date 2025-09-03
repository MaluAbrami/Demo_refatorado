package br.edu.ifsp.demo_clean.dto;

import jakarta.validation.constraints.NotNull;

public class CarroDTO {
    private String nome;
    private String cor;
    private double valor;

    public CarroDTO(){}

    public String getNome() { return this.nome; }
    public String getCor() { return this.cor; }
    public double getValor() { return this.valor; }
}
